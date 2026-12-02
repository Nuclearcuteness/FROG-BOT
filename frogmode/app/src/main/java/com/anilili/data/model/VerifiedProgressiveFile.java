package com.anilili.data.model;

import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public final class VerifiedProgressiveFile {
    public static final int $stable = 0;
    private final String cacheKey;
    private final Long indexOffset;
    private final long size;

    public VerifiedProgressiveFile(String str, long j8, Long l8) {
        AbstractC5444k.m9028h(str, "cacheKey");
        this.cacheKey = str;
        this.size = j8;
        this.indexOffset = l8;
    }

    public static /* synthetic */ VerifiedProgressiveFile copy$default(VerifiedProgressiveFile verifiedProgressiveFile, String str, long j8, Long l8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = verifiedProgressiveFile.cacheKey;
        }
        if ((i8 & 2) != 0) {
            j8 = verifiedProgressiveFile.size;
        }
        if ((i8 & 4) != 0) {
            l8 = verifiedProgressiveFile.indexOffset;
        }
        return verifiedProgressiveFile.copy(str, j8, l8);
    }

    public final String component1() {
        return this.cacheKey;
    }

    public final long component2() {
        return this.size;
    }

    public final Long component3() {
        return this.indexOffset;
    }

    public final VerifiedProgressiveFile copy(String str, long j8, Long l8) {
        AbstractC5444k.m9028h(str, "cacheKey");
        return new VerifiedProgressiveFile(str, j8, l8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerifiedProgressiveFile)) {
            return false;
        }
        VerifiedProgressiveFile verifiedProgressiveFile = (VerifiedProgressiveFile) obj;
        return AbstractC5444k.m9023c(this.cacheKey, verifiedProgressiveFile.cacheKey) && this.size == verifiedProgressiveFile.size && AbstractC5444k.m9023c(this.indexOffset, verifiedProgressiveFile.indexOffset);
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final Long getIndexOffset() {
        return this.indexOffset;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        int hashCode = this.cacheKey.hashCode() * 31;
        long j8 = this.size;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Long l8 = this.indexOffset;
        return i8 + (l8 == null ? 0 : l8.hashCode());
    }

    public String toString() {
        return "VerifiedProgressiveFile(cacheKey=" + this.cacheKey + ", size=" + this.size + ", indexOffset=" + this.indexOffset + ")";
    }
}
