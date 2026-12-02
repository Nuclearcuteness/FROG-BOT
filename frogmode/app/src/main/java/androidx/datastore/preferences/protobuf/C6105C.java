package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.C */
/* loaded from: classes.dex */
public class C6105C extends IOException {

    /* renamed from: m */
    public boolean f24615m;

    /* renamed from: a */
    public static C6105C m10313a() {
        return new C6105C("Protocol message had invalid UTF-8.");
    }

    /* renamed from: b */
    public static C6104B m10314b() {
        return new C6104B("Protocol message tag had invalid wire type.");
    }

    /* renamed from: c */
    public static C6105C m10315c() {
        return new C6105C("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: d */
    public static C6105C m10316d() {
        return new C6105C("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: e */
    public static C6105C m10317e() {
        return new C6105C("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
