package p340m7;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import p259d7.AbstractC6904o;
import p302i7.C8380b;

/* renamed from: m7.f */
/* loaded from: classes3.dex */
public abstract class AbstractC10208f {

    /* renamed from: a */
    public static final Collection f43581a;

    static {
        try {
            f43581a = AbstractC6904o.m12199B0(AbstractC6904o.m12202o0(Arrays.asList(new C8380b()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
