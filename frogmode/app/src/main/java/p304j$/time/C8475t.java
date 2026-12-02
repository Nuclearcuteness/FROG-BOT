package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import p304j$.time.zone.C8502f;
import p304j$.time.zone.C8503g;
import p304j$.time.zone.C8505i;
import p304j$.util.Objects;

/* renamed from: j$.time.t */
/* loaded from: classes2.dex */
public final class C8475t extends ZoneId {

    /* renamed from: d */
    public static final /* synthetic */ int f36300d = 0;
    private static final long serialVersionUID = 8386373296231747096L;

    /* renamed from: b */
    public final String f36301b;

    /* renamed from: c */
    public final transient C8502f f36302c;

    /* renamed from: Y */
    public static C8475t m14344Y(String str, boolean z8) {
        C8502f c8502f;
        Objects.m14410a(str, "zoneId");
        int length = str.length();
        if (length >= 2) {
            for (int i8 = 0; i8 < length; i8++) {
                char charAt = str.charAt(i8);
                if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && ((charAt != '/' || i8 == 0) && ((charAt < '0' || charAt > '9' || i8 == 0) && ((charAt != '~' || i8 == 0) && ((charAt != '.' || i8 == 0) && ((charAt != '_' || i8 == 0) && ((charAt != '+' || i8 == 0) && (charAt != '-' || i8 == 0))))))))) {
                    throw new C8388b("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
                }
            }
            try {
                c8502f = C8505i.m14396a(str);
            } catch (C8503g e3) {
                if (z8) {
                    throw e3;
                }
                c8502f = null;
            }
            return new C8475t(str, c8502f);
        }
        throw new C8388b("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
    }

    public C8475t(String str, C8502f c8502f) {
        this.f36301b = str;
        this.f36302c = c8502f;
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: n */
    public final String mo14181n() {
        return this.f36301b;
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: T */
    public final C8502f mo14179T() {
        C8502f c8502f = this.f36302c;
        return c8502f != null ? c8502f : C8505i.m14396a(this.f36301b);
    }

    private Object writeReplace() {
        return new C8472q((byte) 7, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p304j$.time.ZoneId
    /* renamed from: X */
    public final void mo14180X(ObjectOutput objectOutput) {
        objectOutput.writeByte(7);
        objectOutput.writeUTF(this.f36301b);
    }
}
