package p414v7;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import p406u7.InterfaceC11321a;

/* renamed from: v7.a */
/* loaded from: classes.dex */
public abstract class AbstractC11582a implements KSerializer {
    /* renamed from: a */
    public abstract Object mo18845a();

    /* renamed from: b */
    public abstract int mo18846b(Object obj);

    /* renamed from: c */
    public abstract Iterator mo18847c(Object obj);

    /* renamed from: d */
    public abstract int mo18840d(Object obj);

    @Override // kotlinx.serialization.KSerializer
    public Object deserialize(Decoder decoder) {
        return m18858e(decoder);
    }

    /* renamed from: e */
    public final Object m18858e(Decoder decoder) {
        Object mo18845a = mo18845a();
        int mo18846b = mo18846b(mo18845a);
        InterfaceC11321a mo15789a = decoder.mo15789a(getDescriptor());
        while (true) {
            int mo18536n = mo15789a.mo18536n(getDescriptor());
            if (mo18536n == -1) {
                mo15789a.mo16087b(getDescriptor());
                return mo18848h(mo18845a);
            }
            mo18841f(mo15789a, mo18536n + mo18846b, mo18845a);
        }
    }

    /* renamed from: f */
    public abstract void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj);

    /* renamed from: g */
    public abstract Object mo18842g(Object obj);

    /* renamed from: h */
    public abstract Object mo18848h(Object obj);
}
