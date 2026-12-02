package p300i5;

import java.util.List;
import p150R4.C3929o1;
import p186V6.InterfaceC5040a;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p261e0.AbstractC6929b;

/* renamed from: i5.W3 */
/* loaded from: classes3.dex */
public abstract class AbstractC8008W3 {

    /* renamed from: a */
    public static final C5173z f33583a = new C5173z(new C6365P(17));

    /* renamed from: b */
    public static final C5173z f33584b = new C5173z(new C6365P(17));

    /* renamed from: a */
    public static final void m13695a(InterfaceC5040a interfaceC5040a, List list, boolean z8, boolean z9, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(list, "sources");
        c5155q.m8509a0(759398292);
        int i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8 | (c5155q.m8524i(list) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128) | (c5155q.m8522h(z9) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC7937O3.m13557g("Sources", "Video sources", "Close sources", interfaceC5040a, z9, AbstractC6929b.m12224b(-1945809136, new C3929o1(list, z8, 3), c5155q), c5155q, ((i9 << 9) & 7168) | 197046 | ((i9 << 3) & 57344));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7999V3(interfaceC5040a, list, z8, z9, i8);
        }
    }
}
