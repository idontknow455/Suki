package support;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HandlerImpl_fcf564 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ Context f6rOkeW;
    public final /* synthetic */ Thread.UncaughtExceptionHandler whjgU;

    public /* synthetic */ HandlerImpl_fcf564(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f6rOkeW = context;
        this.whjgU = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Context context = this.f6rOkeW;
        try {
            context.getClass();
            File file = new File(context.getFilesDir(), "crash.log");
            thread.getClass();
            th.getClass();
            GQ54eJClC.NrZbcH(file, k91.EdgpIq(context, thread, th));
        } catch (Throwable unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.whjgU;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
