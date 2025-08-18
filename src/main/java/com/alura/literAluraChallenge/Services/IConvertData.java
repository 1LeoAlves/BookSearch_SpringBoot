package com.alura.literAluraChallenge.Services;

public interface IConvertData {
    <T> T  obterDados(String json, Class<T> classe);
}