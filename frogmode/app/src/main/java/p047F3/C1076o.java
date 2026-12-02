package p047F3;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import p056G3.AbstractC1242a;
import p125O4.C3424o0;
import p195W6.AbstractC5444k;

/* renamed from: F3.o */
/* loaded from: classes.dex */
public final class C1076o {

    /* renamed from: a */
    public final Context f3802a;

    /* renamed from: b */
    public final String f3803b;

    /* renamed from: f */
    public Executor f3807f;

    /* renamed from: g */
    public Executor f3808g;

    /* renamed from: h */
    public C3424o0 f3809h;

    /* renamed from: i */
    public boolean f3810i;

    /* renamed from: l */
    public boolean f3813l;

    /* renamed from: p */
    public HashSet f3817p;

    /* renamed from: c */
    public final ArrayList f3804c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f3805d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f3806e = new ArrayList();

    /* renamed from: j */
    public final int f3811j = 1;

    /* renamed from: k */
    public boolean f3812k = true;

    /* renamed from: m */
    public final long f3814m = -1;

    /* renamed from: n */
    public final C1077p f3815n = new C1077p(0);

    /* renamed from: o */
    public final LinkedHashSet f3816o = new LinkedHashSet();

    public C1076o(Context context, String str) {
        this.f3802a = context;
        this.f3803b = str;
    }

    /* renamed from: a */
    public final void m2156a(AbstractC1242a... abstractC1242aArr) {
        if (this.f3817p == null) {
            this.f3817p = new HashSet();
        }
        for (AbstractC1242a abstractC1242a : abstractC1242aArr) {
            HashSet hashSet = this.f3817p;
            AbstractC5444k.m9025e(hashSet);
            hashSet.add(Integer.valueOf(abstractC1242a.f4303a));
            HashSet hashSet2 = this.f3817p;
            AbstractC5444k.m9025e(hashSet2);
            hashSet2.add(Integer.valueOf(abstractC1242a.f4304b));
        }
        this.f3815n.m2157a((AbstractC1242a[]) Arrays.copyOf(abstractC1242aArr, abstractC1242aArr.length));
    }
}
