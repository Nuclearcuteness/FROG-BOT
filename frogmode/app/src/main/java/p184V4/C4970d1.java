package p184V4;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;
import p193W4.EnumC5375m2;
import p195W6.AbstractC5444k;
import p228a5.EnumC6010t;
import p266e7.AbstractC7049p;
import p276g.C7330a;
import p342n0.EnumC10262u;

/* renamed from: V4.d1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4970d1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f19993m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f19994n;

    public /* synthetic */ C4970d1(InterfaceC5042c interfaceC5042c, int i8) {
        this.f19993m = i8;
        this.f19994n = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        Object obj3;
        Intent intent;
        ArrayList<String> stringArrayListExtra;
        String str;
        String obj4;
        switch (this.f19993m) {
            case 0:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                this.f19994n.mo350c(Boolean.valueOf(enumC10262u.m16368b() || enumC10262u.m16367a()));
                break;
            case 1:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "route");
                Iterator it = EnumC5375m2.f21819u.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (AbstractC5444k.m9023c(((EnumC5375m2) obj2).name(), str2)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                EnumC5375m2 enumC5375m2 = (EnumC5375m2) obj2;
                if (enumC5375m2 != null) {
                    this.f19994n.mo350c(enumC5375m2);
                }
                break;
            case 2:
                String str3 = (String) obj;
                Iterator it2 = EnumC6010t.f23889p.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj3 = it2.next();
                        if (AbstractC5444k.m9023c(((EnumC6010t) obj3).name(), str3)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                EnumC6010t enumC6010t = (EnumC6010t) obj3;
                if (enumC6010t != null) {
                    this.f19994n.mo350c(enumC6010t);
                }
                break;
            case 3:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                this.f19994n.mo350c(AbstractC7049p.m12332D1(20, str4));
                break;
            default:
                C7330a c7330a = (C7330a) obj;
                AbstractC5444k.m9028h(c7330a, "result");
                if (c7330a.f30102m == -1 && (intent = c7330a.f30103n) != null && (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")) != null && (str = (String) AbstractC1147p.m2301M0(stringArrayListExtra)) != null && (obj4 = AbstractC7049p.m12333E1(str).toString()) != null) {
                    if (obj4.length() <= 0) {
                        obj4 = null;
                    }
                    if (obj4 != null) {
                        this.f19994n.mo350c(obj4);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
