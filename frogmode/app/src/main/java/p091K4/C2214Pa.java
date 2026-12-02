package p091K4;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p125O4.C3266E;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p260e.C6922j;
import p273f5.AbstractC7277l1;

/* renamed from: K4.Pa */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2214Pa extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f8051u = 1;

    /* renamed from: v */
    public final /* synthetic */ Object f8052v;

    /* renamed from: w */
    public final /* synthetic */ Object f8053w;

    /* renamed from: x */
    public final /* synthetic */ Object f8054x;

    /* renamed from: y */
    public final /* synthetic */ Object f8055y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2214Pa(Context context, C6922j c6922j, C5136g0 c5136g0, C5136g0 c5136g02) {
        super(1, AbstractC5443j.class, "chooseDownloadDestination", "SettingsScreen$chooseDownloadDestination(Landroid/content/Context;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/anilili/data/settings/DownloadDestination;)V", 0);
        this.f8052v = context;
        this.f8053w = c6922j;
        this.f8054x = c5136g0;
        this.f8055y = c5136g02;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2 = this.f8053w;
        Object obj3 = this.f8054x;
        Object obj4 = this.f8052v;
        Object obj5 = this.f8055y;
        switch (this.f8051u) {
            case 0:
                C2130Ja c2130Ja = (C2130Ja) obj;
                AbstractC5444k.m9028h(c2130Ja, "p0");
                return C2241Ra.m4392a((HashMap) obj4, (C2241Ra) obj3, (HashMap) obj2, (AtomicReference) obj5, c2130Ja);
            default:
                EnumC2932r enumC2932r = (EnumC2932r) obj;
                AbstractC5444k.m9028h(enumC2932r, "p0");
                List list = AbstractC7277l1.f29576a;
                C5136g0 c5136g0 = (C5136g0) obj5;
                if (enumC2932r.m5223c()) {
                    C3266E c3266e = C3266E.f11788a;
                    Context context = (Context) obj4;
                    if (C3266E.m5835c(c3266e) && !c3266e.m5836a(context)) {
                        ((C5136g0) obj3).setValue(enumC2932r);
                        c5136g0.setValue(null);
                        ((C6922j) obj2).m12217t0("android.permission.WRITE_EXTERNAL_STORAGE");
                        return C0900B.f3255a;
                    }
                }
                c5136g0.setValue(null);
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5176m0(enumC2932r);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2214Pa(HashMap hashMap, C2241Ra c2241Ra, HashMap hashMap2, AtomicReference atomicReference) {
        super(1, AbstractC5443j.class, "episodesOf", "build$episodesOf(Ljava/util/HashMap;Lcom/anilili/data/remote/RareAnimesProvider;Ljava/util/HashMap;Ljava/util/concurrent/atomic/AtomicReference;Lcom/anilili/data/remote/RareAnimesParser$SearchResult;)Ljava/util/List;", 0);
        this.f8052v = hashMap;
        this.f8054x = c2241Ra;
        this.f8053w = hashMap2;
        this.f8055y = atomicReference;
    }
}
