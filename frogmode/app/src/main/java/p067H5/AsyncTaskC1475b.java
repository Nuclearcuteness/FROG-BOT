package p067H5;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6685d;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.C6697g;
import p007A7.C0178b;
import p049F5.BinderC1085A;
import p049F5.C1097e;
import p083J5.C1930b;
import p185V5.BinderC5038b;

/* renamed from: H5.b */
/* loaded from: classes3.dex */
public final class AsyncTaskC1475b extends AsyncTask {

    /* renamed from: c */
    public static final C1930b f5148c = new C1930b("FetchBitmapTask", null);

    /* renamed from: a */
    public final InterfaceC1478e f5149a;

    /* renamed from: b */
    public final C0178b f5150b;

    public AsyncTaskC1475b(Context context, int i8, int i9, C0178b c0178b) {
        InterfaceC1478e interfaceC1478e;
        this.f5150b = c0178b;
        Context applicationContext = context.getApplicationContext();
        BinderC1085A binderC1085A = new BinderC1085A(this);
        C1930b c1930b = AbstractC6685d.f26976a;
        try {
            C6697g m11930b = AbstractC6685d.m11930b(applicationContext.getApplicationContext());
            BinderC5038b binderC5038b = new BinderC5038b(applicationContext.getApplicationContext());
            Parcel m9626D0 = m11930b.m9626D0(m11930b.m9630k0(), 8);
            int readInt = m9626D0.readInt();
            m9626D0.recycle();
            interfaceC1478e = readInt >= 233700000 ? m11930b.m11994V1(binderC5038b, new BinderC5038b(this), binderC1085A, i8, i9) : m11930b.m11993U1(new BinderC5038b(this), binderC1085A, i8, i9);
        } catch (C1097e | RemoteException e3) {
            AbstractC6685d.f26976a.m3976a(e3, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", C6697g.class.getSimpleName());
            interfaceC1478e = null;
        }
        this.f5149a = interfaceC1478e;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        InterfaceC1478e interfaceC1478e;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length != 1 || (uri = uriArr[0]) == null || (interfaceC1478e = this.f5149a) == null) {
            return null;
        }
        try {
            C1476c c1476c = (C1476c) interfaceC1478e;
            Parcel m9630k0 = c1476c.m9630k0();
            AbstractC6753u.m12046c(m9630k0, uri);
            Parcel m9626D0 = c1476c.m9626D0(m9630k0, 1);
            Bitmap bitmap = (Bitmap) AbstractC6753u.m12044a(m9626D0, Bitmap.CREATOR);
            m9626D0.recycle();
            return bitmap;
        } catch (RemoteException e3) {
            f5148c.m3976a(e3, "Unable to call %s on %s.", "doFetch", InterfaceC1478e.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C0178b c0178b = this.f5150b;
        if (c0178b != null) {
            InterfaceC1474a interfaceC1474a = (InterfaceC1474a) c0178b.f636q;
            if (interfaceC1474a != null) {
                interfaceC1474a.mo3161f(bitmap);
            }
            c0178b.f635p = null;
        }
    }
}
