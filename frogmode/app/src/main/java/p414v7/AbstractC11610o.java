package p414v7;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.o */
/* loaded from: classes.dex */
public abstract class AbstractC11610o extends AbstractC11582a {

    /* renamed from: a */
    public final KSerializer f49257a;

    public AbstractC11610o(KSerializer kSerializer) {
        this.f49257a = kSerializer;
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: f */
    public void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        mo18857i(obj, i8, interfaceC11321a.mo16095u(getDescriptor(), i8, this.f49257a, null));
    }

    /* renamed from: i */
    public abstract void mo18857i(Object obj, int i8, Object obj2);

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Object obj) {
        int mo18840d = mo18840d(obj);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC11322b mo15805h = encoder.mo15805h(descriptor, mo18840d);
        Iterator mo18847c = mo18847c(obj);
        for (int i8 = 0; i8 < mo18840d; i8++) {
            mo15805h.mo16154i(getDescriptor(), i8, this.f49257a, mo18847c.next());
        }
        mo15805h.mo16153b(descriptor);
    }
}
