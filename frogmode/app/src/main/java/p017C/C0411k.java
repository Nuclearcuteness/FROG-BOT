package p017C;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import android.support.v4.media.session.C6062z;
import p041E6.C0900B;
import p081J3.InterfaceC1906e;
import p090K3.C1991h;
import p180V0.AbstractC4860i;
import p180V0.C4850E;
import p180V0.C4861j;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4851F;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p207Y0.C5712c;

/* renamed from: C.k */
/* loaded from: classes.dex */
public final class C0411k extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f1409n;

    /* renamed from: o */
    public final /* synthetic */ Object f1410o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0411k(int i8, Object obj) {
        super(4);
        this.f1409n = i8;
        this.f1410o = obj;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f1409n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c0404d) ? 4 : 2;
                }
                if ((intValue & 131) == 130 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    ((InterfaceC5045f) this.f1410o).mo360e(c0404d, c5155q, Integer.valueOf(intValue & 14));
                }
                return C0900B.f3255a;
            case 1:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                AbstractC5444k.m9025e(sQLiteQuery);
                ((InterfaceC1906e) this.f1410o).mo2165e(new C1991h(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            default:
                int i8 = ((C4867p) obj3).f19464a;
                int i9 = ((C4868q) obj4).f19465a;
                C5712c c5712c = (C5712c) this.f1410o;
                InterfaceC4851F m8030b = ((C4861j) c5712c.f22649e).m8030b((AbstractC4860i) obj, (C4871t) obj2, i8, i9);
                if (m8030b instanceof C4850E) {
                    Object obj5 = ((C4850E) m8030b).f19429m;
                    AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj5;
                }
                C6062z c6062z = new C6062z(m8030b, c5712c.f22654j);
                c5712c.f22654j = c6062z;
                return c6062z.m10075I();
        }
    }
}
