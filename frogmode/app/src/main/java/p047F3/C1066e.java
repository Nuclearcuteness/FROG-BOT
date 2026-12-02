package p047F3;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import p081J3.InterfaceC1903b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: F3.e */
/* loaded from: classes.dex */
public final class C1066e {

    /* renamed from: a */
    public final Context f3765a;

    /* renamed from: b */
    public final String f3766b;

    /* renamed from: c */
    public final InterfaceC1903b f3767c;

    /* renamed from: d */
    public final C1077p f3768d;

    /* renamed from: e */
    public final ArrayList f3769e;

    /* renamed from: f */
    public final boolean f3770f;

    /* renamed from: g */
    public final int f3771g;

    /* renamed from: h */
    public final Executor f3772h;

    /* renamed from: i */
    public final Executor f3773i;

    /* renamed from: j */
    public final boolean f3774j;

    /* renamed from: k */
    public final boolean f3775k;

    /* renamed from: l */
    public final LinkedHashSet f3776l;

    /* renamed from: m */
    public final ArrayList f3777m;

    /* renamed from: n */
    public final ArrayList f3778n;

    public C1066e(Context context, String str, InterfaceC1903b interfaceC1903b, C1077p c1077p, ArrayList arrayList, boolean z8, int i8, Executor executor, Executor executor2, boolean z9, boolean z10, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        AbstractC5444k.m9028h(c1077p, "migrationContainer");
        AbstractC5147m.m8455z(i8, "journalMode");
        AbstractC5444k.m9028h(executor, "queryExecutor");
        AbstractC5444k.m9028h(executor2, "transactionExecutor");
        AbstractC5444k.m9028h(arrayList2, "typeConverters");
        AbstractC5444k.m9028h(arrayList3, "autoMigrationSpecs");
        this.f3765a = context;
        this.f3766b = str;
        this.f3767c = interfaceC1903b;
        this.f3768d = c1077p;
        this.f3769e = arrayList;
        this.f3770f = z8;
        this.f3771g = i8;
        this.f3772h = executor;
        this.f3773i = executor2;
        this.f3774j = z9;
        this.f3775k = z10;
        this.f3776l = linkedHashSet;
        this.f3777m = arrayList2;
        this.f3778n = arrayList3;
    }
}
