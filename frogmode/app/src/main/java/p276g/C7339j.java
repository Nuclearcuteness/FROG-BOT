package p276g;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;
import p195W6.AbstractC5444k;

/* renamed from: g.j */
/* loaded from: classes3.dex */
public final class C7339j implements Parcelable {
    public static final Parcelable.Creator<C7339j> CREATOR = new C3563z(13);

    /* renamed from: m */
    public final IntentSender f30120m;

    /* renamed from: n */
    public final Intent f30121n;

    /* renamed from: o */
    public final int f30122o;

    /* renamed from: p */
    public final int f30123p;

    public C7339j(IntentSender intentSender, Intent intent, int i8, int i9) {
        AbstractC5444k.m9028h(intentSender, "intentSender");
        this.f30120m = intentSender;
        this.f30121n = intent;
        this.f30122o = i8;
        this.f30123p = i9;
    }

    /* renamed from: a */
    public final Intent m12668a() {
        return this.f30121n;
    }

    /* renamed from: b */
    public final int m12669b() {
        return this.f30122o;
    }

    /* renamed from: c */
    public final int m12670c() {
        return this.f30123p;
    }

    /* renamed from: d */
    public final IntentSender m12671d() {
        return this.f30120m;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        AbstractC5444k.m9028h(parcel, "dest");
        parcel.writeParcelable(this.f30120m, i8);
        parcel.writeParcelable(this.f30121n, i8);
        parcel.writeInt(this.f30122o);
        parcel.writeInt(this.f30123p);
    }
}
