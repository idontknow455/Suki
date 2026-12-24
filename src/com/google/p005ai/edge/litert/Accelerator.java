package com.google.p005ai.edge.litert;

import p000.Da39ps;
import support.NetworkCallback_dd8298;
import p000.lwH0w;
import p000.rFNUJbAal;
import p000.xYdseCv;

/* JADX INFO: loaded from: classes.dex */
public enum Accelerator {
    NONE(0),
    CPU(1),
    GPU(2),
    NPU(3);

    private final int value;
    private static final /* synthetic */ Da39ps $ENTRIES = rFNUJbAal.O6GpiiET(values());
    public static final Companion Companion = new Companion(null);

    Accelerator(int i) {
        this.value = i;
    }

    public static Da39ps getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public final Accelerator of$third_party_odml_litert_litert_kotlin_litert_api_for_maven(int i) {
            Accelerator accelerator = Accelerator.NONE;
            if (i == accelerator.getValue()) {
                return accelerator;
            }
            Accelerator accelerator2 = Accelerator.CPU;
            if (i == accelerator2.getValue()) {
                return accelerator2;
            }
            Accelerator accelerator3 = Accelerator.GPU;
            if (i == accelerator3.getValue()) {
                return accelerator3;
            }
            Accelerator accelerator4 = Accelerator.NPU;
            if (i == accelerator4.getValue()) {
                return accelerator4;
            }
            NetworkCallback_dd8298.wZgCypW(lwH0w.pCMOplmOO(i, "Invalid accelerator value: "));
            return null;
        }

        private Companion() {
        }
    }
}
