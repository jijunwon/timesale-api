package com.junwon.timesale.common;

public class TimeSaleNotFoundException extends RuntimeException {

    public TimeSaleNotFoundException(Long id) {
        super("타임세일을 찾을 수 없습니다. id=" + id);
    }
}