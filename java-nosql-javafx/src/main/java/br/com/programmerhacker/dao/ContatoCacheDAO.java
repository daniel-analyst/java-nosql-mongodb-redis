package br.com.programmerhacker.dao;

import br.com.programmerhacker.config.RedisConfig;
import br.com.programmerhacker.model.ContatoModel;
import com.google.gson.Gson;
import redis.clients.jedis.Jedis;

public class ContatoCacheDAO {

    private static final int TTL = 60;

    private final Gson gson;

    public ContatoCacheDAO() {
        this.gson = new Gson();
    }

    public void cadastrar(ContatoModel contatoModel) {
        try (Jedis jedis = RedisConfig.getJedisPool().getResource()) {
                String chave = this.gerarChave(contatoModel.getId().toHexString());
            if (!jedis.exists(chave)) {
                String json = this.gson.toJson(contatoModel);
                jedis.setex(chave, TTL, json);
            }
        }
    }

    public ContatoModel recuperar(String id) {
        try (Jedis jedis = RedisConfig.getJedisPool().getResource()) {
            String chave = this.gerarChave(id);
            String json = jedis.get(chave);

            if (json != null) {
                ContatoModel contatoModel = gson.fromJson(json, ContatoModel.class);
                contatoModel.setTelefone(contatoModel.getTelefone() + " -> Cache Redis");
                contatoModel.setNome(contatoModel.getNome() + " -> Cache Redis");
                contatoModel.setEmail(contatoModel.getEmail() + " -> Cache Redis");

                return contatoModel;
            }

            return null;
        }
    }

    public void deletarPorId(String id) {
        try (Jedis jedis = RedisConfig.getJedisPool().getResource()) {
            String chave = this.gerarChave(id);
            jedis.del(chave);
        }
    }

    public void limparTudo() {
        try (Jedis jedis = RedisConfig.getJedisPool().getResource()) {
            jedis.keys("contato:*").forEach(jedis::del);
        }
    }

    public boolean existe(String id) {
        try (Jedis jedis = RedisConfig.getJedisPool().getResource()) {
            String chave = this.gerarChave(id);
            return jedis.exists(chave);
        }
    }

    private String gerarChave(String id) {
        return "contato:" + id;
    }
}
