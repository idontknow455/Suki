package com.google.p005ai.edge.litert;

/* JADX INFO: loaded from: classes.dex */
public final class LiteRtException extends Exception {
    private final Status status;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiteRtException(int i, String str) {
        this(Status.Companion.fromCode(i), str);
        str.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiteRtException(Status status, String str) {
        super(str);
        status.getClass();
        str.getClass();
        this.status = status;
    }
}
