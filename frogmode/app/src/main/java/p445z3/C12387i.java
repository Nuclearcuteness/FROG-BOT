package p445z3;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.EnumC6223p;
import java.util.UUID;
import p195W6.AbstractC5444k;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* renamed from: z3.i */
/* loaded from: classes.dex */
public final class C12387i {
    /* renamed from: a */
    public static C12391m m19627a(Context context, AbstractC12403y abstractC12403y, Bundle bundle, EnumC6223p enumC6223p, C12397s c12397s) {
        String uuid = UUID.randomUUID().toString();
        AbstractC5444k.m9027g(uuid, "randomUUID().toString()");
        AbstractC5444k.m9028h(abstractC12403y, "destination");
        AbstractC5444k.m9028h(enumC6223p, "hostLifecycleState");
        return new C12391m(context, abstractC12403y, bundle, enumC6223p, c12397s, uuid, null);
    }

    /* renamed from: b */
    public static EnumC12436d m19628b() {
        C12438e c12438e = C12438e.f52436a;
        if (C12438e.m19668c() != null) {
            return EnumC12436d.f52428o;
        }
        if (C12447k.f52465h.getValue() != null) {
            return EnumC12436d.f52429p;
        }
        return null;
    }
}
