package com.google.p005ai.edge.litert;

import java.util.Arrays;
import java.util.Set;
import org.mozilla.javascript.Token;
import p000.A8MsDJ;
import p000.Da39ps;
import support.Support_340a26;
import p000.L8WylxF6;
import support.SupportTostring_a86e5b;
import support.Support_205ba0;
import p000.cHVQD;
import p000.fQrfCTWK;
import p000.gFtJR2g0;
import p000.h2YQEP;
import support.SupportAawjf6fh_019c81;
import p000.ml5g8EE;
import p000.rFNUJbAal;
import support.SupportAawjf6fh_730b25;
import p000.umLoksz;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes.dex */
public interface ModelProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ModelProvider staticModel(final Type type, final String str, final Accelerator... acceleratorArr) {
            type.getClass();
            str.getClass();
            acceleratorArr.getClass();
            return new ModelProvider() { // from class: com.google.ai.edge.litert.ModelProvider$Companion$staticModel$1
                @Override // com.google.p005ai.edge.litert.ModelProvider
                public Object download(Support_205ba0 skjdi) {
                    return SupportTostring_a86e5b.f6rOkeW;
                }

                @Override // com.google.p005ai.edge.litert.ModelProvider
                public Set<Accelerator> getCompatibleAccelerators() {
                    Accelerator[] acceleratorArr2 = acceleratorArr;
                    return acceleratorArr2.length == 0 ? L8WylxF6.O6GpiiET(Accelerator.CPU) : L8WylxF6.v1apS(Arrays.copyOf(acceleratorArr2, acceleratorArr2.length));
                }

                @Override // com.google.p005ai.edge.litert.ModelProvider
                public String getPath() {
                    return str;
                }

                @Override // com.google.p005ai.edge.litert.ModelProvider
                public ModelProvider.Type getType() {
                    return type;
                }

                @Override // com.google.p005ai.edge.litert.ModelProvider
                public boolean isReady() {
                    return true;
                }
            };
        }
    }

    public enum Type {
        ASSET,
        FILE;

        private static final /* synthetic */ Da39ps $ENTRIES = rFNUJbAal.O6GpiiET(values());

        public static Da39ps getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.google.ai.edge.litert.ModelProvider$downloadFuture$1 */
    @A8MsDJ(m0c = "com.google.ai.edge.litert.ModelProvider$downloadFuture$1", m1f = "ModelProvider.kt", m2l = {Token.GETVAR}, m3m = "invokeSuspend", m4v = 2)
    public static final class C01041 extends ml5g8EE implements Support_340a26 {
        int label;

        public C01041(Support_205ba0 skjdi) {
            super(2, skjdi);
        }

        @Override // p000.NiMjmtpSR
        public final Support_205ba0 create(Object obj, Support_205ba0 skjdi) {
            return ModelProvider.this.new C01041(skjdi);
        }

        @Override // support.Support_340a26
        public final Object invoke(umLoksz umloksz, Support_205ba0 skjdi) {
            return ((C01041) create(umloksz, skjdi)).invokeSuspend(SupportTostring_a86e5b.f6rOkeW);
        }

        @Override // p000.NiMjmtpSR
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                ModelProvider modelProvider = ModelProvider.this;
                this.label = 1;
                Object objDownload = modelProvider.download(this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (objDownload == chvqd) {
                    return chvqd;
                }
            } else {
                if (i != 1) {
                    xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            }
            return null;
        }
    }

    static ModelProvider staticModel(Type type, String str, Accelerator... acceleratorArr) {
        return Companion.staticModel(type, str, acceleratorArr);
    }

    Object download(Support_205ba0 skjdi);

    default h2YQEP downloadFuture(fQrfCTWK fqrfctwk) {
        fqrfctwk.getClass();
        return gFtJR2g0.UhKhm3qDn(SupportAawjf6fh_019c81.K9OlLG(fqrfctwk.HFMOOd6dn()), new C01041(null));
    }

    Set<Accelerator> getCompatibleAccelerators();

    String getPath();

    Type getType();

    boolean isReady();
}
