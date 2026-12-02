package kotlinx.serialization.encoding;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p100L4.C2792A;
import p406u7.InterfaceC11322b;

/* loaded from: classes.dex */
public interface Encoder {
    /* renamed from: D */
    void mo15799D(String str);

    /* renamed from: a */
    InterfaceC11322b mo15800a(SerialDescriptor serialDescriptor);

    /* renamed from: d */
    C2792A mo15801d();

    /* renamed from: e */
    void mo15802e();

    /* renamed from: f */
    void mo15803f(double d8);

    /* renamed from: g */
    void mo15804g(short s7);

    /* renamed from: h */
    InterfaceC11322b mo15805h(SerialDescriptor serialDescriptor, int i8);

    /* renamed from: k */
    void mo15806k(byte b8);

    /* renamed from: l */
    void mo15807l(boolean z8);

    /* renamed from: m */
    void mo15808m(SerialDescriptor serialDescriptor, int i8);

    /* renamed from: p */
    void mo15809p(int i8);

    /* renamed from: q */
    Encoder mo15810q(SerialDescriptor serialDescriptor);

    /* renamed from: s */
    void mo15811s(KSerializer kSerializer, Object obj);

    /* renamed from: t */
    void mo15812t(float f8);

    /* renamed from: w */
    void mo15813w(long j8);

    /* renamed from: z */
    void mo15814z(char c6);
}
