package p028D1;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p304j$.util.Objects;
import p339m6.InterfaceC10200y;

/* renamed from: D1.t */
/* loaded from: classes3.dex */
public final class C0548t implements InterfaceC0546r, InterfaceC10200y {

    /* renamed from: m */
    public final String f1918m;

    public /* synthetic */ C0548t(String str, boolean z8) {
        this.f1918m = str;
    }

    /* renamed from: e */
    public static C0548t m1359e(C5642y c5642y) {
        String str;
        c5642y.m9409O(2);
        int m9396B = c5642y.m9396B();
        int i8 = m9396B >> 1;
        int m9396B2 = ((c5642y.m9396B() >> 3) & 31) | ((m9396B & 1) << 5);
        if (i8 == 4 || i8 == 5 || i8 == 7 || i8 == 8) {
            str = "dvhe";
        } else if (i8 == 9) {
            str = "dvav";
        } else {
            if (i8 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i8 < 10 ? ".0" : ".");
        sb.append(i8);
        sb.append(m9396B2 < 10 ? ".0" : ".");
        sb.append(m9396B2);
        return new C0548t(sb.toString(), false);
    }

    /* renamed from: b */
    public void m1360b(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f1918m);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    /* renamed from: c */
    public String m1361c(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        m1360b(sb, it);
        return sb.toString();
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public /* bridge */ /* synthetic */ void mo107d(Object obj) {
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: j */
    public boolean mo1358j(CharSequence charSequence, int i8, int i9, C0522B c0522b) {
        if (!TextUtils.equals(charSequence.subSequence(i8, i9), this.f1918m)) {
            return true;
        }
        c0522b.f1876c = (c0522b.f1876c & 3) | 4;
        return false;
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        AbstractC5622e.m9365l("MediaNtfMng", "custom command " + this.f1918m + " produced an error: " + th.getMessage(), th);
    }

    public C0548t(String str) {
        str.getClass();
        this.f1918m = str;
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: a */
    public Object mo1357a() {
        return this;
    }
}
