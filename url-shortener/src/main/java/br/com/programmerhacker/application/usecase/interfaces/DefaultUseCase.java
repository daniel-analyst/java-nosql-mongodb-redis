package br.com.programmerhacker.application.usecase.interfaces;

import io.smallrye.mutiny.Uni;

public interface DefaultUseCase<R, P> {
    Uni<R> execute(P p);
}
