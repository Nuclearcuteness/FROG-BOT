package p196W7;

import java.util.Locale;

/* renamed from: W7.X */
/* loaded from: classes3.dex */
public enum C5505X extends EnumC5549m1 {
    public C5505X() {
        super("RcdataLessthanSign", 10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        if (r1 >= r8.f22248p) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        if (c5511a.m9122J('/')) {
            c5501v.m9104e();
            c5501v.m9100a(EnumC5549m1.f22363x);
            return;
        }
        if (c5511a.f22253u && c5511a.m9124O() && c5501v.f22237o != null) {
            if (c5501v.f22238p == null) {
                c5501v.f22238p = "</" + c5501v.f22237o;
            }
            String str = c5501v.f22238p;
            if (str.equals(c5511a.f22256x)) {
                int i8 = c5511a.f22257y;
                if (i8 == -1) {
                    r3 = false;
                }
                if (!r3) {
                    AbstractC5492Q m9103d = c5501v.m9103d(false);
                    m9103d.m9083j(c5501v.f22237o);
                    c5501v.f22232j = m9103d;
                    c5501v.m9110k();
                    c5501v.m9114o(EnumC5549m1.f22355t);
                    return;
                }
            }
            c5511a.f22256x = str;
            Locale locale = Locale.ENGLISH;
            int m9126R = c5511a.m9126R(str.toLowerCase(locale));
            if (m9126R > -1) {
                c5511a.f22257y = c5511a.f22248p + m9126R;
            } else {
                int m9126R2 = c5511a.m9126R(str.toUpperCase(locale));
                r3 = m9126R2 > -1;
                c5511a.f22257y = r3 ? c5511a.f22248p + m9126R2 : -1;
            }
            if (!r3) {
            }
        }
        c5501v.m9105f('<');
        c5501v.m9114o(EnumC5549m1.f22345o);
    }
}
