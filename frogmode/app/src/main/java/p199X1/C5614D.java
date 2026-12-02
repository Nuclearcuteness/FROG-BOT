package p199X1;

import android.os.Handler;
import java.util.ArrayList;
import p129P.AbstractC3489c;

/* renamed from: X1.D */
/* loaded from: classes3.dex */
public final class C5614D {

    /* renamed from: b */
    public static final ArrayList f22437b = new ArrayList(50);

    /* renamed from: a */
    public final Handler f22438a;

    public C5614D(Handler handler) {
        this.f22438a = handler;
    }

    /* renamed from: e */
    public static C5613C m9240e() {
        C5613C c5613c;
        ArrayList arrayList = f22437b;
        synchronized (arrayList) {
            try {
                c5613c = arrayList.isEmpty() ? new C5613C() : (C5613C) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5613c;
    }

    /* renamed from: a */
    public final C5613C m9241a(int i8) {
        C5613C m9240e = m9240e();
        m9240e.f22436a = this.f22438a.obtainMessage(i8);
        return m9240e;
    }

    /* renamed from: b */
    public final C5613C m9242b(int i8, int i9, int i10) {
        C5613C m9240e = m9240e();
        m9240e.f22436a = this.f22438a.obtainMessage(i8, i9, i10);
        return m9240e;
    }

    /* renamed from: c */
    public final C5613C m9243c(int i8, Object obj) {
        C5613C m9240e = m9240e();
        m9240e.f22436a = this.f22438a.obtainMessage(i8, obj);
        return m9240e;
    }

    /* renamed from: d */
    public final C5613C m9244d(Object obj, int i8, int i9, int i10) {
        C5613C m9240e = m9240e();
        m9240e.f22436a = this.f22438a.obtainMessage(i8, i9, i10, obj);
        return m9240e;
    }

    /* renamed from: f */
    public final boolean m9245f(Runnable runnable) {
        return this.f22438a.post(runnable);
    }

    /* renamed from: g */
    public final void m9246g(int i8) {
        AbstractC3489c.m6489z(i8 != 0);
        this.f22438a.removeMessages(i8);
    }

    /* renamed from: h */
    public final boolean m9247h(int i8) {
        return this.f22438a.sendEmptyMessage(i8);
    }
}
