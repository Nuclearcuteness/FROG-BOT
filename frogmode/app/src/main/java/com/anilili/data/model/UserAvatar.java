package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;

/* loaded from: classes3.dex */
public final class UserAvatar {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String large;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return UserAvatar$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserAvatar() {
        this((String) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ UserAvatar copy$default(UserAvatar userAvatar, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = userAvatar.large;
        }
        return userAvatar.copy(str);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(UserAvatar userAvatar, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && userAvatar.large == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, C11589d0.f49223a, userAvatar.large);
    }

    public final String component1() {
        return this.large;
    }

    public final UserAvatar copy(String str) {
        return new UserAvatar(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserAvatar) && AbstractC5444k.m9023c(this.large, ((UserAvatar) obj).large);
    }

    public final String getLarge() {
        return this.large;
    }

    public int hashCode() {
        String str = this.large;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC5147m.m8443n("UserAvatar(large=", this.large, ")");
    }

    public /* synthetic */ UserAvatar(int i8, String str, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.large = null;
        } else {
            this.large = str;
        }
    }

    public UserAvatar(String str) {
        this.large = str;
    }

    public /* synthetic */ UserAvatar(String str, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : str);
    }
}
