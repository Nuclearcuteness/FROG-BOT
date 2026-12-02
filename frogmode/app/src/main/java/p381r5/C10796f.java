package p381r5;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import p288h2.C7541b;

/* renamed from: r5.f */
/* loaded from: classes3.dex */
public final class C10796f {

    /* renamed from: a */
    public final C7541b f45971a;

    /* renamed from: b */
    public final C10794d f45972b;

    /* renamed from: c */
    public final HashMap f45973c;

    public C10796f(Context context, C10794d c10794d) {
        C7541b c7541b = new C7541b(context);
        this.f45973c = new HashMap();
        this.f45971a = c7541b;
        this.f45972b = c10794d;
    }

    /* renamed from: a */
    public final synchronized InterfaceC10797g m17341a(String str) {
        if (this.f45973c.containsKey(str)) {
            return (InterfaceC10797g) this.f45973c.get(str);
        }
        CctBackendFactory m13057i = this.f45971a.m13057i(str);
        if (m13057i == null) {
            return null;
        }
        C10794d c10794d = this.f45972b;
        InterfaceC10797g create = m13057i.create(new C10792b(c10794d.f45966a, c10794d.f45967b, c10794d.f45968c, str));
        this.f45973c.put(str, create);
        return create;
    }
}
