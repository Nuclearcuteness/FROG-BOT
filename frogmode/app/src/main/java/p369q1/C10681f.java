package p369q1;

import java.util.ArrayList;
import p317k2.C8991t;
import p384s.C10817H;
import p386s1.InterfaceC10871a;

/* renamed from: q1.f */
/* loaded from: classes3.dex */
public final class C10681f implements InterfaceC10871a {

    /* renamed from: a */
    public final /* synthetic */ int f45503a;

    /* renamed from: b */
    public final /* synthetic */ Object f45504b;

    public /* synthetic */ C10681f(int i8, Object obj) {
        this.f45503a = i8;
        this.f45504b = obj;
    }

    @Override // p386s1.InterfaceC10871a
    public final void accept(Object obj) {
        switch (this.f45503a) {
            case 0:
                C10682g c10682g = (C10682g) obj;
                if (c10682g == null) {
                    c10682g = new C10682g(-3);
                }
                ((C8991t) this.f45504b).m15091F(c10682g);
                return;
            default:
                C10682g c10682g2 = (C10682g) obj;
                synchronized (AbstractC10683h.f45509c) {
                    try {
                        C10817H c10817h = AbstractC10683h.f45510d;
                        ArrayList arrayList = (ArrayList) c10817h.get((String) this.f45504b);
                        if (arrayList == null) {
                            return;
                        }
                        c10817h.remove((String) this.f45504b);
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ((InterfaceC10871a) arrayList.get(i8)).accept(c10682g2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
