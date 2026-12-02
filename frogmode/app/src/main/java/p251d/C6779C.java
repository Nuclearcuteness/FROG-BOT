package p251d;

import java.util.ListIterator;
import p041E6.C0900B;
import p050F6.C1144m;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: d.C */
/* loaded from: classes.dex */
public final class C6779C extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f27205n;

    /* renamed from: o */
    public final /* synthetic */ C6786J f27206o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6779C(C6786J c6786j, int i8) {
        super(1);
        this.f27205n = i8;
        this.f27206o = c6786j;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f27205n) {
            case 0:
                C6792b c6792b = (C6792b) obj;
                AbstractC5444k.m9028h(c6792b, "backEvent");
                C6786J c6786j = this.f27206o;
                C1144m c1144m = c6786j.f27222b;
                ListIterator listIterator = c1144m.listIterator(c1144m.mo2246a());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((AbstractC6778B) obj2).f27202a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                AbstractC6778B abstractC6778B = (AbstractC6778B) obj2;
                if (c6786j.f27223c != null) {
                    c6786j.m12112b();
                }
                c6786j.f27223c = abstractC6778B;
                if (abstractC6778B != null) {
                    abstractC6778B.mo3600d(c6792b);
                }
                break;
            default:
                C6792b c6792b2 = (C6792b) obj;
                AbstractC5444k.m9028h(c6792b2, "backEvent");
                C6786J c6786j2 = this.f27206o;
                AbstractC6778B abstractC6778B2 = c6786j2.f27223c;
                if (abstractC6778B2 == null) {
                    C1144m c1144m2 = c6786j2.f27222b;
                    ListIterator listIterator2 = c1144m2.listIterator(c1144m2.mo2246a());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((AbstractC6778B) obj3).f27202a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    abstractC6778B2 = (AbstractC6778B) obj3;
                }
                if (abstractC6778B2 != null) {
                    abstractC6778B2.mo3599c(c6792b2);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
