package support;

import com.tsuki.mai.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class RunnableTask_a8c552 implements iOqvwtUm {
    public final /* synthetic */ MainActivity GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ RunnableTask_a8c552(MainActivity mainActivity, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = mainActivity;
    }

    @Override // p000.iOqvwtUm
    public void VjuiSz15(final lavxrMEB lavxrmeb, boolean z) {
        switch (this.VjuiSz15) {
            case 1:
                final MainActivity mainActivity = this.GNJJJSAf;
                final int i = 0;
                Runnable runnable = new Runnable() { // from class: PD96Uu0y
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                ViewClickListener_c7dba1.c3kDDFvK3(mainActivity, lavxrmeb);
                                break;
                            default:
                                ViewClickListener_c7dba1.c3kDDFvK3(mainActivity, lavxrmeb);
                                break;
                        }
                    }
                };
                if (!q24bbNs0.VjuiSz15.get()) {
                    runnable.run();
                }
                break;
            default:
                if (z && lavxrmeb != null) {
                    final MainActivity mainActivity2 = this.GNJJJSAf;
                    final int i2 = 1;
                    Runnable runnable2 = new Runnable() { // from class: PD96Uu0y
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    ViewClickListener_c7dba1.c3kDDFvK3(mainActivity2, lavxrmeb);
                                    break;
                                default:
                                    ViewClickListener_c7dba1.c3kDDFvK3(mainActivity2, lavxrmeb);
                                    break;
                            }
                        }
                    };
                    if (!q24bbNs0.VjuiSz15.get()) {
                        runnable2.run();
                    }
                    break;
                }
                break;
        }
    }
}
