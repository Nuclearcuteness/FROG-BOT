package androidx.mediarouter.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import com.frogmode.skeleton.R;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import p012B3.C0335e;
import p012B3.C0336f;
import p304j$.util.Objects;

/* renamed from: androidx.mediarouter.app.C */
/* loaded from: classes3.dex */
public final class AsyncTaskC6236C extends AsyncTask {

    /* renamed from: a */
    public final Bitmap f24983a;

    /* renamed from: b */
    public final Uri f24984b;

    /* renamed from: c */
    public int f24985c;

    /* renamed from: d */
    public final /* synthetic */ DialogC6247N f24986d;

    public AsyncTaskC6236C(DialogC6247N dialogC6247N) {
        this.f24986d = dialogC6247N;
        MediaDescriptionCompat mediaDescriptionCompat = dialogC6247N.f25064X;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24029q;
        if (bitmap != null && bitmap.isRecycled()) {
            Log.w("MediaRouteCtrlDialog", "Can't fetch the given art bitmap because it's already recycled.");
            bitmap = null;
        }
        this.f24983a = bitmap;
        MediaDescriptionCompat mediaDescriptionCompat2 = dialogC6247N.f25064X;
        this.f24984b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f24030r : null;
    }

    /* renamed from: a */
    public final BufferedInputStream m10615a(Uri uri) {
        InputStream openInputStream;
        String lowerCase = uri.getScheme().toLowerCase();
        if ("android.resource".equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
            openInputStream = this.f24986d.f25080z.getContentResolver().openInputStream(uri);
        } else {
            URLConnection openConnection = new URL(uri.toString()).openConnection();
            openConnection.setConnectTimeout(30000);
            openConnection.setReadTimeout(30000);
            openInputStream = openConnection.getInputStream();
        }
        if (openInputStream == null) {
            return null;
        }
        return new BufferedInputStream(openInputStream);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x002f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:48), block:B:61:0x002f */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        BufferedInputStream bufferedInputStream;
        InputStream inputStream2 = null;
        Bitmap bitmap = this.f24983a;
        if (bitmap == null) {
            Uri uri = this.f24984b;
            try {
                if (uri != null) {
                    try {
                        bufferedInputStream = m10615a(uri);
                        try {
                            try {
                                if (bufferedInputStream == null) {
                                    Log.w("MediaRouteCtrlDialog", "Unable to open: " + uri);
                                    if (bufferedInputStream == null) {
                                        return null;
                                    }
                                } else {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    BitmapFactory.decodeStream(bufferedInputStream, null, options);
                                    if (options.outWidth != 0 && options.outHeight != 0) {
                                        try {
                                            bufferedInputStream.reset();
                                        } catch (IOException unused) {
                                            bufferedInputStream.close();
                                            bufferedInputStream = m10615a(uri);
                                            if (bufferedInputStream == null) {
                                                Log.w("MediaRouteCtrlDialog", "Unable to open: " + uri);
                                                if (bufferedInputStream == null) {
                                                    return null;
                                                }
                                            }
                                        }
                                        options.inJustDecodeBounds = false;
                                        options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / this.f24986d.f25080z.getResources().getDimensionPixelSize(R.dimen.mr_cast_meta_art_size)));
                                        if (isCancelled()) {
                                            bufferedInputStream.close();
                                            return null;
                                        }
                                        bitmap = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                                        try {
                                            bufferedInputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                }
                                bufferedInputStream.close();
                                return null;
                            } catch (IOException unused3) {
                                return null;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            Log.w("MediaRouteCtrlDialog", "Unable to open: " + uri, e);
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            bitmap = null;
                            if (bitmap == null) {
                            }
                            if (bitmap != null) {
                                C0335e c0335e = new C0335e(bitmap);
                                c0335e.f1106a = 1;
                                ArrayList arrayList = c0335e.m847a().f1122a;
                                this.f24985c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((C0336f) Collections.unmodifiableList(arrayList).get(0)).f1115d;
                            }
                            return bitmap;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        bufferedInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                }
                bitmap = null;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
            }
        }
        if (bitmap == null && bitmap.isRecycled()) {
            Log.w("MediaRouteCtrlDialog", "Can't use recycled bitmap: " + bitmap);
            return null;
        }
        if (bitmap != null && bitmap.getWidth() < bitmap.getHeight()) {
            C0335e c0335e2 = new C0335e(bitmap);
            c0335e2.f1106a = 1;
            ArrayList arrayList2 = c0335e2.m847a().f1122a;
            this.f24985c = Collections.unmodifiableList(arrayList2).isEmpty() ? 0 : ((C0336f) Collections.unmodifiableList(arrayList2).get(0)).f1115d;
        }
        return bitmap;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        DialogC6247N dialogC6247N = this.f24986d;
        dialogC6247N.f25065Y = null;
        Bitmap bitmap2 = dialogC6247N.f25066Z;
        Bitmap bitmap3 = this.f24983a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.f24984b;
        if (equals && Objects.equals(dialogC6247N.f25067a0, uri)) {
            return;
        }
        dialogC6247N.f25066Z = bitmap3;
        dialogC6247N.f25069c0 = bitmap;
        dialogC6247N.f25067a0 = uri;
        dialogC6247N.f25070d0 = this.f24985c;
        dialogC6247N.f25068b0 = true;
        dialogC6247N.m10641n();
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        DialogC6247N dialogC6247N = this.f24986d;
        dialogC6247N.f25068b0 = false;
        dialogC6247N.f25069c0 = null;
        dialogC6247N.f25070d0 = 0;
    }
}
