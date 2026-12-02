package androidx.mediarouter.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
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

/* renamed from: androidx.mediarouter.app.o */
/* loaded from: classes3.dex */
public final class AsyncTaskC6265o extends AsyncTask {

    /* renamed from: a */
    public final Bitmap f25160a;

    /* renamed from: b */
    public final Uri f25161b;

    /* renamed from: c */
    public int f25162c;

    /* renamed from: d */
    public long f25163d;

    /* renamed from: e */
    public final /* synthetic */ DialogC6269s f25164e;

    public AsyncTaskC6265o(DialogC6269s dialogC6269s) {
        this.f25164e = dialogC6269s;
        MediaDescriptionCompat mediaDescriptionCompat = dialogC6269s.f25209h0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f24029q;
        if (bitmap != null && bitmap.isRecycled()) {
            Log.w("MediaRouteCtrlDialog", "Can't fetch the given art bitmap because it's already recycled.");
            bitmap = null;
        }
        this.f25160a = bitmap;
        MediaDescriptionCompat mediaDescriptionCompat2 = dialogC6269s.f25209h0;
        this.f25161b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f24030r : null;
    }

    /* renamed from: a */
    public final BufferedInputStream m10662a(Uri uri) {
        InputStream openInputStream;
        String lowerCase = uri.getScheme().toLowerCase();
        if ("android.resource".equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
            openInputStream = this.f25164e.f25226v.getContentResolver().openInputStream(uri);
        } else {
            URLConnection openConnection = new URL(uri.toString()).openConnection();
            int i8 = DialogC6269s.f25174B0;
            openConnection.setConnectTimeout(i8);
            openConnection.setReadTimeout(i8);
            openInputStream = openConnection.getInputStream();
        }
        if (openInputStream == null) {
            return null;
        }
        return new BufferedInputStream(openInputStream);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x002f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:48), block:B:61:0x002f */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f4  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        BufferedInputStream bufferedInputStream;
        InputStream inputStream2 = null;
        Bitmap bitmap = this.f25160a;
        if (bitmap == null) {
            Uri uri = this.f25161b;
            try {
                if (uri != null) {
                    try {
                        bufferedInputStream = m10662a(uri);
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
                                            bufferedInputStream = m10662a(uri);
                                            if (bufferedInputStream == null) {
                                                Log.w("MediaRouteCtrlDialog", "Unable to open: " + uri);
                                                if (bufferedInputStream == null) {
                                                    return null;
                                                }
                                            }
                                        }
                                        options.inJustDecodeBounds = false;
                                        options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / this.f25164e.m10674n(options.outWidth, options.outHeight)));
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
                                this.f25162c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((C0336f) Collections.unmodifiableList(arrayList).get(0)).f1115d;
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
            this.f25162c = Collections.unmodifiableList(arrayList2).isEmpty() ? 0 : ((C0336f) Collections.unmodifiableList(arrayList2).get(0)).f1115d;
        }
        return bitmap;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        DialogC6269s dialogC6269s = this.f25164e;
        dialogC6269s.f25210i0 = null;
        Bitmap bitmap2 = dialogC6269s.f25211j0;
        Bitmap bitmap3 = this.f25160a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.f25161b;
        if (equals && Objects.equals(dialogC6269s.f25212k0, uri)) {
            return;
        }
        dialogC6269s.f25211j0 = bitmap3;
        dialogC6269s.f25214m0 = bitmap;
        dialogC6269s.f25212k0 = uri;
        dialogC6269s.f25215n0 = this.f25162c;
        dialogC6269s.f25213l0 = true;
        dialogC6269s.m10678s(SystemClock.uptimeMillis() - this.f25163d > 120);
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        this.f25163d = SystemClock.uptimeMillis();
        DialogC6269s dialogC6269s = this.f25164e;
        dialogC6269s.f25213l0 = false;
        dialogC6269s.f25214m0 = null;
        dialogC6269s.f25215n0 = 0;
    }
}
