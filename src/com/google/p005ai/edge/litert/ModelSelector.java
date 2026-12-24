package com.google.p005ai.edge.litert;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import org.mozilla.javascript.Token;
import p000.A8MsDJ;
import support.Support_340a26;
import p000.L8WylxF6;
import support.SupportTostring_a86e5b;
import support.Support_205ba0;
import p000.ZoQjxgQI;
import p000.cHVQD;
import p000.fQrfCTWK;
import p000.gFtJR2g0;
import p000.h2YQEP;
import support.SupportAawjf6fh_019c81;
import p000.ml5g8EE;
import support.SupportAawjf6fh_730b25;
import p000.umLoksz;
import p000.xYdseCv;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes.dex */
public final class ModelSelector {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ModelSelector";
    private final Set<ModelProvider> modelProviders;

    /* JADX INFO: renamed from: com.google.ai.edge.litert.ModelSelector$selectModel$1 */
    @A8MsDJ(m0c = "com.google.ai.edge.litert.ModelSelector", m1f = "ModelProvider.kt", m2l = {Token.ASSIGN_MUL, Token.ELSE, Token.LABEL}, m3m = "selectModel", m4v = 2)
    public static final class C01051 extends ZoQjxgQI {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01051(Support_205ba0 skjdi) {
            super(skjdi);
        }

        @Override // p000.NiMjmtpSR
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSelector.this.selectModel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.ai.edge.litert.ModelSelector$selectModelFuture$1 */
    @A8MsDJ(m0c = "com.google.ai.edge.litert.ModelSelector$selectModelFuture$1", m1f = "ModelProvider.kt", m2l = {Token.TO_DOUBLE}, m3m = "invokeSuspend", m4v = 2)
    public static final class C01061 extends ml5g8EE implements Support_340a26 {
        final /* synthetic */ Environment $env;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01061(Environment environment, Support_205ba0 skjdi) {
            super(2, skjdi);
            this.$env = environment;
        }

        @Override // p000.NiMjmtpSR
        public final Support_205ba0 create(Object obj, Support_205ba0 skjdi) {
            return ModelSelector.this.new C01061(this.$env, skjdi);
        }

        @Override // support.Support_340a26
        public final Object invoke(umLoksz umloksz, Support_205ba0 skjdi) {
            return ((C01061) create(umloksz, skjdi)).invokeSuspend(SupportTostring_a86e5b.f6rOkeW);
        }

        @Override // p000.NiMjmtpSR
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    return obj;
                }
                xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            ModelSelector modelSelector = ModelSelector.this;
            Environment environment = this.$env;
            this.label = 1;
            Object objSelectModel = modelSelector.selectModel(environment, this);
            cHVQD chvqd = cHVQD.ADIKda;
            return objSelectModel == chvqd ? chvqd : objSelectModel;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelSelector(ModelProvider... modelProviderArr) {
        this((Set<? extends ModelProvider>) L8WylxF6.v1apS(Arrays.copyOf(modelProviderArr, modelProviderArr.length)));
        modelProviderArr.getClass();
    }

    private final ModelProvider ensureModelFileAvailable(ModelProvider modelProvider) {
        if (modelProvider.isReady()) {
            return modelProvider;
        }
        xd5R7wH.UgSSdblux("Model is not ready to be used yet.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x011a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[PHI: r1 r12
  0x00b1: PHI (r1v2 ??) = (r1v25 ??), (r1v26 ??), (r1v27 ??) binds: [B:48:0x00ae, B:38:0x008b, B:40:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r12v2 ??) = (r12v33 ??), (r12v34 ??), (r12v35 ??) binds: [B:48:0x00ae, B:38:0x008b, B:40:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0 A[Catch: IllegalStateException -> 0x0100, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0100, blocks: (B:62:0x00ea, B:64:0x00f0), top: B:100:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0112 A[PHI: r1 r12 r13
  0x0112: PHI (r1v4 ??) = (r1v19 ??), (r1v20 ??), (r1v21 ??) binds: [B:59:0x00e0, B:61:0x00e8, B:72:0x010d] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r12v6 ??) = (r12v28 ??), (r12v29 ??), (r12v12 ??) binds: [B:59:0x00e0, B:61:0x00e8, B:72:0x010d] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r13v9 com.google.ai.edge.litert.ModelProvider) = 
  (r13v7 com.google.ai.edge.litert.ModelProvider)
  (r13v7 com.google.ai.edge.litert.ModelProvider)
  (r13v13 com.google.ai.edge.litert.ModelProvider)
 binds: [B:59:0x00e0, B:61:0x00e8, B:72:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x0146  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154 A[Catch: IllegalStateException -> 0x0033, TryCatch #1 {IllegalStateException -> 0x0033, blocks: (B:14:0x002e, B:95:0x0165, B:88:0x014e, B:90:0x0154), top: B:102:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0163  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fc, code lost:
    
        if (r13.download(r0) == r6) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.ai.edge.litert.ModelSelector] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.ai.edge.litert.Environment] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21, types: [com.google.ai.edge.litert.ModelProvider] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.google.ai.edge.litert.ModelProvider] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.ai.edge.litert.ModelProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.google.ai.edge.litert.ModelProvider, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object selectModel(Environment environment, Support_205ba0 skjdi) {
        C01051 c01051;
        ?? r12;
        ?? r1;
        ?? r2;
        ?? r13;
        Iterator it;
        Object next;
        ModelProvider modelProvider;
        boolean zContains;
        ?? r3;
        ModelProvider modelProvider2;
        IllegalStateException e;
        ?? r7;
        ?? r14;
        ?? r4;
        Iterator it2;
        Object next2;
        ModelProvider modelProvider3;
        ModelProvider modelProvider4;
        ?? r8;
        Object next3;
        if (skjdi instanceof C01051) {
            c01051 = (C01051) skjdi;
            int i = c01051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01051.label = i - Integer.MIN_VALUE;
            } else {
                c01051 = new C01051(skjdi);
            }
        } else {
            c01051 = new C01051(skjdi);
        }
        Object obj = c01051.result;
        ?? r5 = c01051.label;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            try {
                if (r5 == 0) {
                    SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                    Set<Accelerator> availableAccelerators = environment.getAvailableAccelerators();
                    Iterator it3 = this.modelProviders.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (!((ModelProvider) next3).getCompatibleAccelerators().contains(Accelerator.NPU));
                    ModelProvider modelProvider5 = (ModelProvider) next3;
                    r1 = availableAccelerators;
                    r12 = modelProvider5;
                    if (modelProvider5 == null) {
                        ?? r10 = r1;
                        r2 = r12;
                        r13 = r10;
                        it = this.modelProviders.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            r7 = (ModelProvider) next;
                            if (!r7.getCompatibleAccelerators().contains(Accelerator.GPU)) {
                            }
                        }
                        modelProvider = (ModelProvider) next;
                        r4 = r2;
                        r14 = r13;
                        if (modelProvider != null) {
                            it2 = this.modelProviders.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                r8 = (ModelProvider) next2;
                                if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU)) {
                                }
                            }
                            modelProvider3 = (ModelProvider) next2;
                            if (modelProvider3 != null) {
                                if (!modelProvider3.isReady()) {
                                    c01051.L$0 = modelProvider3;
                                    c01051.L$1 = null;
                                    c01051.L$2 = null;
                                    c01051.label = 3;
                                    if (modelProvider3.download(c01051) != chvqd) {
                                        modelProvider4 = modelProvider3;
                                        modelProvider3 = modelProvider4;
                                    }
                                }
                            }
                            xd5R7wH.UgSSdblux("No model is available.");
                            return null;
                        }
                        zContains = r13.contains(Accelerator.GPU);
                        r4 = r2;
                        r14 = r13;
                        if (!zContains) {
                            if (!modelProvider.isReady()) {
                                c01051.L$0 = r13;
                                c01051.L$1 = r2;
                                c01051.L$2 = modelProvider;
                                c01051.label = 2;
                            }
                            r3 = r13;
                            modelProvider2 = modelProvider;
                            r2 = r2;
                            return ensureModelFileAvailable(modelProvider2);
                        }
                        it2 = this.modelProviders.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            r8 = (ModelProvider) next2;
                            if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU)) {
                            }
                        }
                        modelProvider3 = (ModelProvider) next2;
                        if (modelProvider3 != null) {
                            if (!modelProvider3.isReady()) {
                                c01051.L$0 = modelProvider3;
                                c01051.L$1 = null;
                                c01051.L$2 = null;
                                c01051.label = 3;
                                if (modelProvider3.download(c01051) != chvqd) {
                                    modelProvider4 = modelProvider3;
                                    modelProvider3 = modelProvider4;
                                }
                            }
                        }
                        xd5R7wH.UgSSdblux("No model is available.");
                        return null;
                        return ensureModelFileAvailable(modelProvider3);
                    }
                    boolean zContains2 = availableAccelerators.contains(Accelerator.NPU);
                    r1 = availableAccelerators;
                    r12 = modelProvider5;
                    if (!zContains2) {
                        ?? r11 = r1;
                        r2 = r12;
                        r13 = r11;
                        it = this.modelProviders.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            r7 = (ModelProvider) next;
                            if (!r7.getCompatibleAccelerators().contains(Accelerator.GPU) && !r7.equals(r2)) {
                                break;
                            }
                        }
                        modelProvider = (ModelProvider) next;
                        r4 = r2;
                        r14 = r13;
                        if (modelProvider != null) {
                            it2 = this.modelProviders.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                r8 = (ModelProvider) next2;
                                if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU)) {
                                }
                            }
                            modelProvider3 = (ModelProvider) next2;
                            if (modelProvider3 != null) {
                                if (!modelProvider3.isReady()) {
                                    c01051.L$0 = modelProvider3;
                                    c01051.L$1 = null;
                                    c01051.L$2 = null;
                                    c01051.label = 3;
                                    if (modelProvider3.download(c01051) != chvqd) {
                                        modelProvider4 = modelProvider3;
                                        modelProvider3 = modelProvider4;
                                    }
                                }
                            }
                            xd5R7wH.UgSSdblux("No model is available.");
                            return null;
                        }
                        zContains = r13.contains(Accelerator.GPU);
                        r4 = r2;
                        r14 = r13;
                        if (!zContains) {
                            it2 = this.modelProviders.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                r8 = (ModelProvider) next2;
                                if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU) && !r8.equals(r4) && !r8.equals(modelProvider)) {
                                    break;
                                }
                            }
                            modelProvider3 = (ModelProvider) next2;
                            if (modelProvider3 != null && r14.contains(Accelerator.CPU)) {
                                if (!modelProvider3.isReady()) {
                                    c01051.L$0 = modelProvider3;
                                    c01051.L$1 = null;
                                    c01051.L$2 = null;
                                    c01051.label = 3;
                                    if (modelProvider3.download(c01051) != chvqd) {
                                        modelProvider4 = modelProvider3;
                                        modelProvider3 = modelProvider4;
                                    }
                                }
                            }
                            xd5R7wH.UgSSdblux("No model is available.");
                            return null;
                        }
                        try {
                            if (!modelProvider.isReady()) {
                                c01051.L$0 = r13;
                                c01051.L$1 = r2;
                                c01051.L$2 = modelProvider;
                                c01051.label = 2;
                            }
                            r3 = r13;
                            modelProvider2 = modelProvider;
                            r2 = r2;
                            return ensureModelFileAvailable(modelProvider2);
                        } catch (IllegalStateException e2) {
                            r3 = r13;
                            modelProvider2 = modelProvider;
                            e = e2;
                            e.getMessage();
                            modelProvider = modelProvider2;
                            r14 = r3;
                            r4 = r2;
                            it2 = this.modelProviders.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                r8 = (ModelProvider) next2;
                                if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU)) {
                                }
                            }
                            modelProvider3 = (ModelProvider) next2;
                            if (modelProvider3 != null) {
                                if (!modelProvider3.isReady()) {
                                    c01051.L$0 = modelProvider3;
                                    c01051.L$1 = null;
                                    c01051.L$2 = null;
                                    c01051.label = 3;
                                    if (modelProvider3.download(c01051) != chvqd) {
                                        modelProvider4 = modelProvider3;
                                        modelProvider3 = modelProvider4;
                                    }
                                }
                                return ensureModelFileAvailable(modelProvider3);
                            }
                            xd5R7wH.UgSSdblux("No model is available.");
                            return null;
                        }
                        return ensureModelFileAvailable(modelProvider3);
                    }
                    boolean zIsReady = modelProvider5.isReady();
                    r5 = availableAccelerators;
                    environment = modelProvider5;
                    if (!zIsReady) {
                        c01051.L$0 = availableAccelerators;
                        c01051.L$1 = modelProvider5;
                        c01051.label = 1;
                        Object objDownload = modelProvider5.download(c01051);
                        r5 = availableAccelerators;
                        environment = modelProvider5;
                        if (objDownload == chvqd) {
                        }
                    }
                    return chvqd;
                }
                if (r5 != 1) {
                    if (r5 != 2) {
                        if (r5 != 3) {
                            xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        modelProvider4 = (ModelProvider) c01051.L$0;
                        SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                        modelProvider3 = modelProvider4;
                        return ensureModelFileAvailable(modelProvider3);
                    }
                    modelProvider2 = (ModelProvider) c01051.L$2;
                    r2 = (ModelProvider) c01051.L$1;
                    r3 = (Set) c01051.L$0;
                    try {
                        SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                        r2 = r2;
                        r3 = r3;
                        return ensureModelFileAvailable(modelProvider2);
                    } catch (IllegalStateException e3) {
                        e = e3;
                        e.getMessage();
                        modelProvider = modelProvider2;
                        r14 = r3;
                        r4 = r2;
                        it2 = this.modelProviders.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            r8 = (ModelProvider) next2;
                            if (!r8.getCompatibleAccelerators().contains(Accelerator.CPU)) {
                            }
                        }
                        modelProvider3 = (ModelProvider) next2;
                        if (modelProvider3 != null) {
                            if (!modelProvider3.isReady()) {
                                c01051.L$0 = modelProvider3;
                                c01051.L$1 = null;
                                c01051.L$2 = null;
                                c01051.label = 3;
                                if (modelProvider3.download(c01051) != chvqd) {
                                    modelProvider4 = modelProvider3;
                                    modelProvider3 = modelProvider4;
                                }
                                return chvqd;
                            }
                            return ensureModelFileAvailable(modelProvider3);
                        }
                        xd5R7wH.UgSSdblux("No model is available.");
                        return null;
                    }
                }
                ModelProvider modelProvider6 = (ModelProvider) c01051.L$1;
                Set set = (Set) c01051.L$0;
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                r5 = set;
                environment = modelProvider6;
                return ensureModelFileAvailable(environment);
            } catch (IllegalStateException e4) {
                e4.getMessage();
            }
        } catch (IllegalStateException e5) {
            e5.getMessage();
            r1 = r5;
            r12 = environment;
        }
    }

    public final h2YQEP selectModelFuture(Environment environment, fQrfCTWK fqrfctwk) {
        environment.getClass();
        fqrfctwk.getClass();
        return gFtJR2g0.UhKhm3qDn(SupportAawjf6fh_019c81.K9OlLG(fqrfctwk.HFMOOd6dn()), new C01061(environment, null));
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelSelector(Set<? extends ModelProvider> set) {
        set.getClass();
        this.modelProviders = set;
    }
}
