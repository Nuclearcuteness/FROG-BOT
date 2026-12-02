package p174U3;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import p166T3.C4491G;
import p166T3.C4500a;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p247c4.C6510s;

/* renamed from: U3.z */
/* loaded from: classes.dex */
public final class C4764z {

    /* renamed from: a */
    public final C4500a f18841a;

    /* renamed from: b */
    public final C6507p f18842b;

    /* renamed from: c */
    public final C4743e f18843c;

    /* renamed from: d */
    public final WorkDatabase f18844d;

    /* renamed from: e */
    public final C6510s f18845e;

    /* renamed from: f */
    public final ArrayList f18846f;

    /* renamed from: g */
    public final Context f18847g;

    public C4764z(Context context, C4500a c4500a, C6507p c6507p, C4743e c4743e, WorkDatabase workDatabase, C6510s c6510s, ArrayList arrayList) {
        AbstractC5444k.m9028h(context, "context");
        this.f18841a = c4500a;
        this.f18842b = c6507p;
        this.f18843c = c4743e;
        this.f18844d = workDatabase;
        this.f18845e = c6510s;
        this.f18846f = arrayList;
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "context.applicationContext");
        this.f18847g = applicationContext;
        new C4491G();
    }
}
