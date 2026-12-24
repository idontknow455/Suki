package com.google.p005ai.edge.litert;

import com.google.mediapipe.proto.CalculatorProto;
import com.google.mediapipe.proto.PacketGeneratorProto;
import p000.Da39ps;
import p000.lwH0w;
import p000.rFNUJbAal;
import p000.w0AmcI;
import p000.xYdseCv;

/* JADX INFO: loaded from: classes.dex */
public enum Status {
    Ok(0),
    ErrorInvalidArgument(1),
    ErrorMemoryAllocationFailure(2),
    ErrorRuntimeFailure(3),
    ErrorMissingInputTensor(4),
    ErrorUnsupported(5),
    ErrorNotFound(6),
    ErrorTimeoutExpired(7),
    ErrorWrongVersion(8),
    ErrorUnknown(9),
    ErrorAlreadyExists(10),
    ErrorCancelled(11),
    ErrorFileIO(500),
    ErrorInvalidFlatbuffer(501),
    ErrorDynamicLoading(502),
    ErrorSerialization(503),
    ErrorCompilation(504),
    ErrorIndexOOB(1000),
    ErrorInvalidIrType(CalculatorProto.CalculatorGraphConfig.OPTIONS_FIELD_NUMBER),
    ErrorInvalidGraphInvariant(1002),
    ErrorGraphModification(PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER),
    ErrorInvalidToolConfig(1500),
    LegalizeNoMatch(2000),
    ErrorInvalidLegalization(2001),
    PatternNoMatch(3000),
    ErrorInvalidTransformation(3001),
    ErrorUnsupportedRuntimeVersion(4000),
    ErrorUnsupportedCompilerVersion(4001),
    ErrorIncompatibleByteCodeVersion(4002),
    ErrorUnsupportedShapeInferencedOp(5000),
    ErrorShapeInferenceFailed(5001);

    private final int code;
    private static final /* synthetic */ Da39ps $ENTRIES = rFNUJbAal.O6GpiiET(values());
    public static final Companion Companion = new Companion(null);

    Status(int i) {
        this.code = i;
    }

    public static Da39ps getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public final Status fromCode(int i) {
            Status status;
            Status[] statusArrValues = Status.values();
            int length = statusArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    status = null;
                    break;
                }
                status = statusArrValues[i2];
                if (status.getCode() == i) {
                    break;
                }
                i2++;
            }
            if (status != null) {
                return status;
            }
            w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "Unknown status code: "));
            return null;
        }

        private Companion() {
        }
    }
}
