package support;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.tsuki.mai.MainActivity;
import com.tsuki.mai.effects.loader.SuiteRegistrar;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportCgcjahsiim_3f2a06 {
    public static volatile Context CGCJaHsiIM;
    public static Toast GKq38MfC;
    public static boolean UHRdfFZU;
    public static final SupportCgcjahsiim_3f2a06 VjuiSz15 = new SupportCgcjahsiim_3f2a06();
    public static volatile WeakReference GNJJJSAf = new WeakReference(null);
    public static final ArrayList gF9zmS4 = new ArrayList();

    public static void CGCJaHsiIM(String str, String str2) {
        File fileUHRdfFZU;
        if (str2 != null) {
            try {
                SupportCgcjahsiim_3c7454.IIZXRTC(new File(str2));
            } catch (Throwable unused) {
            }
        }
        if (str == null || (fileUHRdfFZU = UHRdfFZU()) == null) {
            return;
        }
        String string = SupportG6qht2s_f472d8.YlnM712G(str).toString();
        Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9_-]");
        SupportCgcjahsiim_3c7454.UHRdfFZU(patternCompile, "compile(...)");
        SupportCgcjahsiim_3c7454.GKq38MfC(string, "input");
        String strReplaceAll = patternCompile.matcher(string).replaceAll("_");
        SupportCgcjahsiim_3c7454.UHRdfFZU(strReplaceAll, "replaceAll(...)");
        try {
            SupportCgcjahsiim_3c7454.IIZXRTC(new File(fileUHRdfFZU, str));
            SupportCgcjahsiim_3c7454.IIZXRTC(new File(fileUHRdfFZU, strReplaceAll));
        } catch (Throwable unused2) {
        }
        File[] fileArrListFiles = fileUHRdfFZU.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file != null && file.isDirectory()) {
                    String name = file.getName();
                    if (SupportCgcjahsiim_3c7454.GNJJJSAf(name, str) || SupportG6qht2s_f472d8.G6qHT2S(name, strReplaceAll)) {
                        SupportCgcjahsiim_3c7454.IIZXRTC(file);
                    } else {
                        try {
                            File file2 = new File(file, "suite.json");
                            if (file2.exists() && file2.isFile() && str.equals(new JSONObject(SupportCgcjahsiim_c76828.KFWzVXZUa(file2)).optString("id", ""))) {
                                SupportCgcjahsiim_3c7454.IIZXRTC(file);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static final synchronized void GKq38MfC(MainActivity mainActivity) {
        GNJJJSAf = new WeakReference(mainActivity);
        CGCJaHsiIM = mainActivity.getApplicationContext();
        if (!UHRdfFZU) {
            UHRdfFZU = true;
            Thread thread = new Thread(new ViewClickListener_4eff5e(12), "kf-suite-init");
            thread.setDaemon(true);
            thread.start();
        }
    }

    public static File GNJJJSAf(Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        Context context = CGCJaHsiIM;
        if (context == null) {
            throw new IllegalStateException("SuiteManager context is not initialized");
        }
        File file = new File(context.getCacheDir(), "import_temp_" + System.currentTimeMillis() + ".kfpack");
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new FileNotFoundException("Unable to open input stream for " + uri);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        SupportCgcjahsiim_3c7454.c3kDDFvK3(inputStreamOpenInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    SupportCgcjahsiim_3c7454.c3kDDFvK3(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static final void IIZXRTC() {
        ArrayList arrayList;
        synchronized (VjuiSz15) {
            arrayList = new ArrayList(gF9zmS4);
        }
        if (arrayList.isEmpty()) {
            Thread thread = new Thread(new ViewClickListener_4eff5e(11), "kf-suite-catalog");
            thread.setDaemon(true);
            thread.start();
        } else {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                SuiteRegistrar.GNJJJSAf((Support_dbadaf) obj);
            }
        }
    }

    public static File UHRdfFZU() {
        Activity activityGF9zmS4;
        Context applicationContext = CGCJaHsiIM;
        if (applicationContext == null && (activityGF9zmS4 = gF9zmS4()) != null) {
            applicationContext = activityGF9zmS4.getApplicationContext();
            CGCJaHsiIM = applicationContext;
        }
        if (applicationContext != null) {
            return new File(applicationContext.getFilesDir(), "effect_suites");
        }
        return null;
    }

    public static final void VjuiSz15(File file) {
    }

    public static final void be1UVu8(String str) {
        new Handler(Looper.getMainLooper()).post(new RunnableTask_c50f04(str, 1));
    }

    public static final boolean c3kDDFvK3(Activity activity, Uri uri) {
        String lowerCase;
        Uri uri2;
        String lowerCase2;
        String string = uri.toString();
        Locale locale = Locale.ROOT;
        String lowerCase3 = string.toLowerCase(locale);
        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase3, "toLowerCase(...)");
        String path = uri.getPath();
        if (path != null) {
            lowerCase = path.toLowerCase(locale);
            SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        if (!lowerCase3.endsWith(".kfpack") && !lowerCase3.endsWith(".kfplug") && !lowerCase.endsWith(".kfpack") && !lowerCase.endsWith(".kfplug")) {
            try {
                uri2 = uri;
                try {
                    Cursor cursorQuery = activity.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string2 = cursorQuery.getString(0);
                                if (string2 != null) {
                                    lowerCase2 = string2.toLowerCase(locale);
                                    SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase2, "toLowerCase(...)");
                                } else {
                                    lowerCase2 = null;
                                }
                                if (lowerCase2 != null && (lowerCase2.endsWith(".kfpack") || lowerCase2.endsWith(".kfplug"))) {
                                    cursorQuery.close();
                                    return true;
                                }
                            }
                            cursorQuery.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                SupportCgcjahsiim_3c7454.c3kDDFvK3(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                uri2 = uri;
            }
            try {
                InputStream inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri2);
                if (inputStreamOpenInputStream != null) {
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpenInputStream);
                        int i = 0;
                        while (i < 64) {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                i++;
                                String name = nextEntry.getName();
                                if (name == null || !(name.equalsIgnoreCase("suite.json") || name.endsWith("/suite.json"))) {
                                    zipInputStream.closeEntry();
                                } else {
                                    zipInputStream.close();
                                    inputStreamOpenInputStream.close();
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    SupportCgcjahsiim_3c7454.c3kDDFvK3(zipInputStream, th3);
                                    throw th4;
                                }
                            }
                        }
                        zipInputStream.close();
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            SupportCgcjahsiim_3c7454.c3kDDFvK3(inputStreamOpenInputStream, th5);
                            throw th6;
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
            return false;
        }
        return true;
    }

    public static final Activity gF9zmS4() {
        Activity activity = (Activity) GNJJJSAf.get();
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? ViewClickListener_7c92b1.GKq38MfC() : activity;
    }

    public static final synchronized void sJLpDVHI() {
        Support_dbadaf rVOPG4v9fW0KhwPmH4;
        try {
            gF9zmS4.clear();
            File fileUHRdfFZU = UHRdfFZU();
            if (fileUHRdfFZU == null) {
                return;
            }
            if (!fileUHRdfFZU.exists()) {
                fileUHRdfFZU.mkdirs();
            }
            VjuiSz15(fileUHRdfFZU);
            File[] fileArrListFiles = fileUHRdfFZU.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory() && !SupportG6qht2s_f472d8.Zzys6L4(file.getName(), ".") && (rVOPG4v9fW0KhwPmH4 = SupportCgcjahsiim_c76828.w0KhwPmH4(file)) != null) {
                    gF9zmS4.add(rVOPG4v9fW0KhwPmH4);
                    if (SuiteRegistrar.VjuiSz15()) {
                        SuiteRegistrar.GNJJJSAf(rVOPG4v9fW0KhwPmH4);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
