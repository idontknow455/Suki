package support;

import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableTask_fc9528 implements Runnable {
    public final /* synthetic */ File AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ RunnableTask_fc9528(File file, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        File file = this.AAWjF6fH;
        switch (i) {
            case 0:
                SupportAawjf6fh_a91eb1 mr6lo5i = SupportAawjf6fh_a91eb1.f6rOkeW;
                try {
                    SupportAawjf6fh_a91eb1.QVd7WzeM(file);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                CountDownLatch countDownLatch = SupportF6rokew_cc6f42.ul9uLJUM;
                try {
                    List list = SupportF6rokew_cc6f42.f6rOkeW;
                    try {
                        file.getClass();
                        SupportF6rokew_cc6f42.f6rOkeW(file, System.currentTimeMillis());
                        break;
                    } catch (Throwable unused2) {
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            default:
                SupportUgssdblux_cdbc66 gybog = SupportUgssdblux_cdbc66.f6rOkeW;
                try {
                    SupportUgssdblux_cdbc66.UgSSdblux(file);
                    return;
                } catch (Throwable unused3) {
                    return;
                }
        }
    }
}
