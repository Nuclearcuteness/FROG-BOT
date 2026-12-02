package p051F7;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.List;
import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p100L4.C2792A;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p449z7.C12476J;
import p449z7.C12494o;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.InterfaceC12495p;

/* renamed from: F7.f */
/* loaded from: classes.dex */
public abstract class AbstractC1163f {
    static {
        C3591m c3591m = C3591m.f12992p;
        C2792A.m5107l("\"\\");
        C2792A.m5107l("\t ,=");
    }

    /* renamed from: a */
    public static final boolean m2378a(C12476J c12476j) {
        if (AbstractC5444k.m9023c((String) c12476j.f52600m.f5256d, "HEAD")) {
            return false;
        }
        int i8 = c12476j.f52603p;
        return (((i8 >= 100 && i8 < 200) || i8 == 204 || i8 == 304) && AbstractC0387c.m942l(c12476j) == -1 && !"chunked".equalsIgnoreCase(C12476J.m19737c("Transfer-Encoding", c12476j))) ? false : true;
    }

    /* renamed from: b */
    public static final void m2379b(InterfaceC12495p interfaceC12495p, C12505z c12505z, C12503x c12503x) {
        AbstractC5444k.m9028h(interfaceC12495p, "<this>");
        AbstractC5444k.m9028h(c12505z, "url");
        AbstractC5444k.m9028h(c12503x, "headers");
        if (interfaceC12495p == InterfaceC12495p.f52712l) {
            return;
        }
        Pattern pattern = C12494o.f52699j;
        List m11697J = AbstractC6577C.m11697J(c12505z, c12503x);
        if (m11697J.isEmpty()) {
            return;
        }
        interfaceC12495p.mo8659g(c12505z, m11697J);
    }
}
