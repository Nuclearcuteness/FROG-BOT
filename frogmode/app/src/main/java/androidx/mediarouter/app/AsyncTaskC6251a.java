package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.SparseArray;
import p248c5.AbstractC6537b;

/* renamed from: androidx.mediarouter.app.a */
/* loaded from: classes3.dex */
public final class AsyncTaskC6251a extends AsyncTask {

    /* renamed from: a */
    public final int f25094a;

    /* renamed from: b */
    public final Context f25095b;

    /* renamed from: c */
    public final /* synthetic */ C6252b f25096c;

    public AsyncTaskC6251a(C6252b c6252b, int i8, Context context) {
        this.f25096c = c6252b;
        this.f25094a = i8;
        this.f25095b = context;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        SparseArray sparseArray = C6252b.f25097B;
        int i8 = this.f25094a;
        if (((Drawable.ConstantState) sparseArray.get(i8)) == null) {
            return AbstractC6537b.m11485D(this.f25095b, i8);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            C6252b.f25097B.put(this.f25094a, drawable.getConstantState());
        }
        this.f25096c.f25107s = null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Drawable drawable = (Drawable) obj;
        int i8 = this.f25094a;
        C6252b c6252b = this.f25096c;
        if (drawable != null) {
            C6252b.f25097B.put(i8, drawable.getConstantState());
            c6252b.f25107s = null;
        } else {
            Drawable.ConstantState constantState = (Drawable.ConstantState) C6252b.f25097B.get(i8);
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            c6252b.f25107s = null;
        }
        c6252b.setRemoteIndicatorDrawableInternal(drawable);
    }
}
