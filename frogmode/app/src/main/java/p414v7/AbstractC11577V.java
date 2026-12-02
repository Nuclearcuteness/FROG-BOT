package p414v7;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;

/* renamed from: v7.V */
/* loaded from: classes.dex */
public abstract class AbstractC11577V extends AbstractC11610o {

    /* renamed from: b */
    public final C11576U f49208b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC11577V(KSerializer kSerializer) {
        super(kSerializer);
        AbstractC5444k.m9028h(kSerializer, "primitiveSerializer");
        this.f49208b = new C11576U(kSerializer.getDescriptor());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: a */
    public final Object mo18845a() {
        return (AbstractC11575T) mo18842g(mo18843j());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: b */
    public final int mo18846b(Object obj) {
        AbstractC11575T abstractC11575T = (AbstractC11575T) obj;
        AbstractC5444k.m9028h(abstractC11575T, "<this>");
        return abstractC11575T.mo18838d();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: c */
    public final Iterator mo18847c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p414v7.AbstractC11582a, kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return m18858e(decoder);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f49208b;
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: h */
    public final Object mo18848h(Object obj) {
        AbstractC11575T abstractC11575T = (AbstractC11575T) obj;
        AbstractC5444k.m9028h(abstractC11575T, "<this>");
        return abstractC11575T.mo18836a();
    }

    @Override // p414v7.AbstractC11610o
    /* renamed from: i */
    public final void mo18857i(Object obj, int i8, Object obj2) {
        AbstractC5444k.m9028h((AbstractC11575T) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* renamed from: j */
    public abstract Object mo18843j();

    /* renamed from: k */
    public abstract void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8);

    @Override // p414v7.AbstractC11610o, kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int mo18840d = mo18840d(obj);
        C11576U c11576u = this.f49208b;
        InterfaceC11322b mo15805h = encoder.mo15805h(c11576u, mo18840d);
        mo18844k(mo15805h, obj, mo18840d);
        mo15805h.mo16153b(c11576u);
    }
}
