package p406u7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p414v7.C11576U;

/* renamed from: u7.b */
/* loaded from: classes.dex */
public interface InterfaceC11322b {
    /* renamed from: A */
    void mo16146A(C11576U c11576u, int i8, char c6);

    /* renamed from: B */
    void mo16147B(SerialDescriptor serialDescriptor, int i8, long j8);

    /* renamed from: C */
    void mo16148C(SerialDescriptor serialDescriptor, int i8, boolean z8);

    /* renamed from: E */
    void mo16149E(SerialDescriptor serialDescriptor, int i8, String str);

    /* renamed from: F */
    void mo16150F(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj);

    /* renamed from: b */
    void mo16153b(SerialDescriptor serialDescriptor);

    /* renamed from: i */
    void mo16154i(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj);

    /* renamed from: j */
    void mo16155j(C11576U c11576u, int i8, short s7);

    /* renamed from: n */
    boolean mo16156n(SerialDescriptor serialDescriptor, int i8);

    /* renamed from: o */
    Encoder mo16157o(C11576U c11576u, int i8);

    /* renamed from: r */
    void mo16158r(int i8, int i9, SerialDescriptor serialDescriptor);

    /* renamed from: u */
    void mo16159u(C11576U c11576u, int i8, float f8);

    /* renamed from: v */
    void mo16160v(SerialDescriptor serialDescriptor, int i8, double d8);

    /* renamed from: y */
    void mo16161y(C11576U c11576u, int i8, byte b8);
}
