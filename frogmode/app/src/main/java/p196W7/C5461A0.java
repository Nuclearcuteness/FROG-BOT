package p196W7;

/* renamed from: W7.A0 */
/* loaded from: classes3.dex */
public enum C5461A0 extends EnumC5549m1 {
    public C5461A0() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char c6;
        c5511a.m9127S();
        c5511a.m9132c();
        int i8 = c5511a.f22248p;
        int i9 = c5511a.f22249q;
        char[] cArr = c5511a.f22247o;
        int i10 = i8;
        while (i10 < i9 && (c6 = cArr[i10]) != 0 && c6 != '&' && c6 != '\"') {
            i10++;
        }
        c5511a.f22248p = i10;
        String m9116e = i10 > i8 ? C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i8, i10 - i8) : "";
        if (m9116e.length() > 0) {
            c5501v.f22232j.f22213i.m18521y(m9116e);
        } else {
            c5501v.f22232j.f22214j = true;
        }
        int m9127S = c5511a.m9127S();
        char m9133i = c5511a.m9133i();
        if (m9133i == 0) {
            c5501v.m9112m(this);
            c5501v.f22232j.m9080g((char) 65533, m9127S, c5511a.m9127S());
            return;
        }
        if (m9133i == '\"') {
            c5501v.m9114o(EnumC5549m1.f22329a0);
            return;
        }
        if (m9133i != '&') {
            if (m9133i != 65535) {
                c5501v.f22232j.m9080g(m9133i, m9127S, c5511a.m9127S());
                return;
            } else {
                c5501v.m9111l(this);
                c5501v.m9114o(EnumC5549m1.f22341m);
                return;
            }
        }
        int[] m9102c = c5501v.m9102c('\"', true);
        if (m9102c != null) {
            c5501v.f22232j.m9081h(m9127S, c5511a.m9127S(), m9102c);
        } else {
            c5501v.f22232j.m9080g('&', m9127S, c5511a.m9127S());
        }
    }
}
