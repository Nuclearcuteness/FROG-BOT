package p445z3;

import java.util.ArrayList;
import p195W6.AbstractC5444k;
import p227a4.AbstractC5914g;
import p266e7.AbstractC7049p;
import p316k1.AbstractC8970b;
import p384s.C10818I;

/* renamed from: z3.B */
/* loaded from: classes.dex */
public final class C12361B extends AbstractC5914g {

    /* renamed from: f */
    public final C12378T f52190f;

    /* renamed from: g */
    public final String f52191g;

    /* renamed from: h */
    public final ArrayList f52192h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12361B(C12378T c12378t) {
        super(c12378t.m19620b(AbstractC8970b.m15040y(C12362C.class)), (String) null);
        AbstractC5444k.m9028h(c12378t, "provider");
        this.f52192h = new ArrayList();
        this.f52190f = c12378t;
        this.f52191g = "home";
    }

    /* renamed from: g */
    public final C12360A m19577g() {
        int hashCode;
        C12360A c12360a = (C12360A) super.mo366a();
        ArrayList arrayList = this.f52192h;
        AbstractC5444k.m9028h(arrayList, "nodes");
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            AbstractC12403y abstractC12403y = (AbstractC12403y) obj;
            if (abstractC12403y != null) {
                int i9 = abstractC12403y.f52360r;
                String str = abstractC12403y.f52361s;
                if (i9 == 0 && str == null) {
                    throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                }
                String str2 = c12360a.f52361s;
                if (str2 != null && AbstractC5444k.m9023c(str, str2)) {
                    throw new IllegalArgumentException(("Destination " + abstractC12403y + " cannot have the same route as graph " + c12360a).toString());
                }
                if (i9 == c12360a.f52360r) {
                    throw new IllegalArgumentException(("Destination " + abstractC12403y + " cannot have the same id as graph " + c12360a).toString());
                }
                C10818I c10818i = c12360a.f52186v;
                AbstractC12403y abstractC12403y2 = (AbstractC12403y) c10818i.m17378c(i9);
                if (abstractC12403y2 == abstractC12403y) {
                    continue;
                } else {
                    if (abstractC12403y.f52356n != null) {
                        throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                    }
                    if (abstractC12403y2 != null) {
                        abstractC12403y2.f52356n = null;
                    }
                    abstractC12403y.f52356n = c12360a;
                    c10818i.m17380e(abstractC12403y.f52360r, abstractC12403y);
                }
            }
        }
        String str3 = this.f52191g;
        if (str3 == null) {
            if (((String) this.f23363b) != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        if (str3 == null) {
            hashCode = 0;
        } else {
            if (str3.equals(c12360a.f52361s)) {
                throw new IllegalArgumentException(("Start destination " + str3 + " cannot use the same route as the graph " + c12360a).toString());
            }
            if (AbstractC7049p.m12354c1(str3)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            hashCode = "android-app://androidx.navigation/".concat(str3).hashCode();
        }
        c12360a.f52187w = hashCode;
        c12360a.f52189y = str3;
        return c12360a;
    }
}
