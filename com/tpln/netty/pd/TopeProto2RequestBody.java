package com.tpln.netty.pd;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Descriptors.Descriptor;
import com.google.protobuf.Descriptors.FileDescriptor;
import com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner;
import com.google.protobuf.GeneratedMessage.BuilderParent;
import com.google.protobuf.GeneratedMessage.FieldAccessorTable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.util.Objects;

public final class TopeProto2RequestBody {
   private static FileDescriptor descriptor;
   private static Descriptor internal_static_RequestBody_descriptor;
   private static FieldAccessorTable internal_static_RequestBody_fieldAccessorTable;

   static {
      InternalDescriptorAssigner var0 = new InternalDescriptorAssigner() {
         public ExtensionRegistry assignDescriptors(FileDescriptor var1) {
            return null;
         }
      };
      FileDescriptor.internalBuildGeneratedFileFrom(
         new String[]{
            "\n\u001bTopeProto2RequestBody.proto\"7\n\u000bRequestBody\u0012\u000b\n\u0003url\u0018\u0001 \u0002(\t\u0012\r\n\u0005token\u0018\u0002 \u0002(\t\u0012\f\n\u0004data\u0018\u0003 \u0001(\fB\u001f\n\u001dcom.tope365.netty.core.entity"
         },
         new FileDescriptor[0],
         var0
      );
   }

   private TopeProto2RequestBody() {
   }

   public static FileDescriptor getDescriptor() {
      return null;
   }

   public static void registerAllExtensions(ExtensionRegistry var0) {
   }

   public static final class RequestBody extends GeneratedMessage implements TopeProto2RequestBody.RequestBodyOrBuilder {
      public static final int DATA_FIELD_NUMBER = 3;
      public static Parser<TopeProto2RequestBody.RequestBody> PARSER = new AbstractParser<TopeProto2RequestBody.RequestBody>() {
         public TopeProto2RequestBody.RequestBody parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return null;
         }
      };
      public static final int TOKEN_FIELD_NUMBER = 2;
      public static final int URL_FIELD_NUMBER = 1;
      private static final TopeProto2RequestBody.RequestBody defaultInstance;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private ByteString data_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private Object token_;
      private final UnknownFieldSet unknownFields;
      private Object url_;

      static {
         TopeProto2RequestBody.RequestBody var0 = new TopeProto2RequestBody.RequestBody(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private RequestBody(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial com/google/protobuf/GeneratedMessage.<init> ()V
         // 04: aload 0
         // 05: bipush -1
         // 06: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.memoizedIsInitialized B
         // 09: aload 0
         // 0a: bipush -1
         // 0b: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.memoizedSerializedSize I
         // 0e: aload 0
         // 0f: invokespecial com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.initFields ()V
         // 12: invokestatic com/google/protobuf/UnknownFieldSet.newBuilder ()Lcom/google/protobuf/UnknownFieldSet$Builder;
         // 15: astore 5
         // 17: bipush 0
         // 18: istore 3
         // 19: iload 3
         // 1a: ifne be
         // 1d: aload 1
         // 1e: invokevirtual com/google/protobuf/CodedInputStream.readTag ()I
         // 21: istore 4
         // 23: iload 4
         // 25: ifeq 8c
         // 28: iload 4
         // 2a: bipush 10
         // 2c: if_icmpeq 77
         // 2f: iload 4
         // 31: bipush 18
         // 33: if_icmpeq 62
         // 36: iload 4
         // 38: bipush 26
         // 3a: if_icmpeq 4d
         // 3d: aload 0
         // 3e: aload 1
         // 3f: aload 5
         // 41: aload 2
         // 42: iload 4
         // 44: invokevirtual com/google/protobuf/GeneratedMessage.parseUnknownField (Lcom/google/protobuf/CodedInputStream;Lcom/google/protobuf/UnknownFieldSet$Builder;Lcom/google/protobuf/ExtensionRegistryLite;I)Z
         // 47: ifne 19
         // 4a: goto 8c
         // 4d: aload 0
         // 4e: aload 0
         // 4f: getfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 52: bipush 4
         // 53: ior
         // 54: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 57: aload 0
         // 58: aload 1
         // 59: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 5c: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.data_ Lcom/google/protobuf/ByteString;
         // 5f: goto 19
         // 62: aload 0
         // 63: aload 0
         // 64: getfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 67: bipush 2
         // 68: ior
         // 69: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 6c: aload 0
         // 6d: aload 1
         // 6e: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 71: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.token_ Ljava/lang/Object;
         // 74: goto 19
         // 77: aload 0
         // 78: aload 0
         // 79: getfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 7c: bipush 1
         // 7d: ior
         // 7e: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.bitField0_ I
         // 81: aload 0
         // 82: aload 1
         // 83: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 86: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.url_ Ljava/lang/Object;
         // 89: goto 19
         // 8c: bipush 1
         // 8d: istore 3
         // 8e: goto 19
         // 91: astore 1
         // 92: goto af
         // 95: astore 1
         // 96: new com/google/protobuf/InvalidProtocolBufferException
         // 99: astore 2
         // 9a: aload 2
         // 9b: aload 1
         // 9c: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 9f: invokespecial com/google/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // a2: aload 2
         // a3: aload 0
         // a4: invokevirtual com/google/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lcom/google/protobuf/MessageLite;)Lcom/google/protobuf/InvalidProtocolBufferException;
         // a7: athrow
         // a8: astore 1
         // a9: aload 1
         // aa: aload 0
         // ab: invokevirtual com/google/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lcom/google/protobuf/MessageLite;)Lcom/google/protobuf/InvalidProtocolBufferException;
         // ae: athrow
         // af: aload 0
         // b0: aload 5
         // b2: invokevirtual com/google/protobuf/UnknownFieldSet$Builder.build ()Lcom/google/protobuf/UnknownFieldSet;
         // b5: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.unknownFields Lcom/google/protobuf/UnknownFieldSet;
         // b8: aload 0
         // b9: invokevirtual com/google/protobuf/GeneratedMessage.makeExtensionsImmutable ()V
         // bc: aload 1
         // bd: athrow
         // be: aload 0
         // bf: aload 5
         // c1: invokevirtual com/google/protobuf/UnknownFieldSet$Builder.build ()Lcom/google/protobuf/UnknownFieldSet;
         // c4: putfield com/tpln/netty/pd/TopeProto2RequestBody$RequestBody.unknownFields Lcom/google/protobuf/UnknownFieldSet;
         // c7: aload 0
         // c8: invokevirtual com/google/protobuf/GeneratedMessage.makeExtensionsImmutable ()V
         // cb: return
      }

      private RequestBody(com.google.protobuf.GeneratedMessage.Builder<?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private RequestBody(boolean var1) {
         this.unknownFields = UnknownFieldSet.getDefaultInstance();
      }

      public static TopeProto2RequestBody.RequestBody getDefaultInstance() {
         return defaultInstance;
      }

      public static final Descriptor getDescriptor() {
         return TopeProto2RequestBody.access$000();
      }

      private void initFields() {
         this.url_ = "";
         this.token_ = "";
         this.data_ = ByteString.EMPTY;
      }

      public static TopeProto2RequestBody.RequestBody.Builder newBuilder() {
         return TopeProto2RequestBody.RequestBody.Builder.create();
      }

      public static TopeProto2RequestBody.RequestBody.Builder newBuilder(TopeProto2RequestBody.RequestBody var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseDelimitedFrom(InputStream var0) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseDelimitedFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseDelimitedFrom(var0, var1);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(CodedInputStream var0) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(InputStream var0) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2RequestBody.RequestBody parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (TopeProto2RequestBody.RequestBody)PARSER.parseFrom(var0, var1);
      }

      @Override
      public ByteString getData() {
         return this.data_;
      }

      public TopeProto2RequestBody.RequestBody getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Parser<TopeProto2RequestBody.RequestBody> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var2 = 0 + CodedOutputStream.computeBytesSize(1, this.getUrlBytes());
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeBytesSize(2, this.getTokenBytes());
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeBytesSize(3, this.data_);
            }

            var1 = var2 + this.getUnknownFields().getSerializedSize();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      @Override
      public String getToken() {
         ByteString var1 = (ByteString)this.token_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            var1 = var1;
            String var2 = var1.toStringUtf8();
            if (var1.isValidUtf8()) {
               this.token_ = var2;
            }

            return var2;
         }
      }

      @Override
      public ByteString getTokenBytes() {
         ByteString var1 = (ByteString)this.token_;
         if (var1 instanceof String) {
            var1 = ByteString.copyFromUtf8((String)var1);
            this.token_ = var1;
            return var1;
         } else {
            return var1;
         }
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      @Override
      public String getUrl() {
         String var1 = (String)this.url_;
         if (var1 instanceof String) {
            return var1;
         } else {
            ByteString var2 = (ByteString)var1;
            var1 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.url_ = var1;
            }

            return var1;
         }
      }

      @Override
      public ByteString getUrlBytes() {
         ByteString var1 = (ByteString)this.url_;
         if (var1 instanceof String) {
            var1 = ByteString.copyFromUtf8((String)var1);
            this.url_ = var1;
            return var1;
         } else {
            return var1;
         }
      }

      @Override
      public boolean hasData() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasToken() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasUrl() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      protected FieldAccessorTable internalGetFieldAccessorTable() {
         return TopeProto2RequestBody.access$100()
            .ensureFieldAccessorsInitialized(TopeProto2RequestBody.RequestBody.class, TopeProto2RequestBody.RequestBody.Builder.class);
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         boolean var2 = true;
         if (var1 != -1) {
            if (var1 != 1) {
               var2 = false;
            }

            return var2;
         } else if (!this.hasUrl()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.hasToken()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public TopeProto2RequestBody.RequestBody.Builder newBuilderForType() {
         return newBuilder();
      }

      protected TopeProto2RequestBody.RequestBody.Builder newBuilderForType(BuilderParent var1) {
         return new TopeProto2RequestBody.RequestBody.Builder(var1);
      }

      public TopeProto2RequestBody.RequestBody.Builder toBuilder() {
         return newBuilder(this);
      }

      protected Object writeReplace() throws ObjectStreamException {
         return super.writeReplace();
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeBytes(1, this.getUrlBytes());
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeBytes(2, this.getTokenBytes());
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeBytes(3, this.data_);
         }

         this.getUnknownFields().writeTo(var1);
      }

      public static final class Builder
         extends com.google.protobuf.GeneratedMessage.Builder<TopeProto2RequestBody.RequestBody.Builder>
         implements TopeProto2RequestBody.RequestBodyOrBuilder {
         private int bitField0_;
         private ByteString data_;
         private Object token_;
         private Object url_ = "";

         private Builder() {
            this.token_ = "";
            this.data_ = ByteString.EMPTY;
            this.maybeForceBuilderInitialization();
         }

         private Builder(BuilderParent var1) {
            super(var1);
            this.token_ = "";
            this.data_ = ByteString.EMPTY;
            this.maybeForceBuilderInitialization();
         }

         private static TopeProto2RequestBody.RequestBody.Builder create() {
            return new TopeProto2RequestBody.RequestBody.Builder();
         }

         public static final Descriptor getDescriptor() {
            return TopeProto2RequestBody.access$000();
         }

         private void maybeForceBuilderInitialization() {
            TopeProto2RequestBody.RequestBody.access$500();
         }

         public TopeProto2RequestBody.RequestBody build() {
            TopeProto2RequestBody.RequestBody var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw com.google.protobuf.AbstractMessage.Builder.newUninitializedMessageException(var1);
            }
         }

         public TopeProto2RequestBody.RequestBody buildPartial() {
            TopeProto2RequestBody.RequestBody var4 = new TopeProto2RequestBody.RequestBody(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.url_ = this.url_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.token_ = this.token_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.data_ = this.data_;
            var4.bitField0_ = var2;
            this.onBuilt();
            return var4;
         }

         public TopeProto2RequestBody.RequestBody.Builder clear() {
            super.clear();
            this.url_ = "";
            int var1 = this.bitField0_ & -2;
            this.bitField0_ = var1;
            this.token_ = "";
            var1 &= -3;
            this.bitField0_ = var1;
            this.data_ = ByteString.EMPTY;
            this.bitField0_ = var1 & -5;
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder clearData() {
            this.bitField0_ &= -5;
            this.data_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getData();
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder clearToken() {
            this.bitField0_ &= -3;
            this.token_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getToken();
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder clearUrl() {
            this.bitField0_ &= -2;
            this.url_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getUrl();
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         @Override
         public ByteString getData() {
            return this.data_;
         }

         public TopeProto2RequestBody.RequestBody getDefaultInstanceForType() {
            return TopeProto2RequestBody.RequestBody.getDefaultInstance();
         }

         public Descriptor getDescriptorForType() {
            return TopeProto2RequestBody.access$000();
         }

         @Override
         public String getToken() {
            String var1 = (String)this.token_;
            if (!(var1 instanceof String)) {
               var1 = ((ByteString)var1).toStringUtf8();
               this.token_ = var1;
               return var1;
            } else {
               return var1;
            }
         }

         @Override
         public ByteString getTokenBytes() {
            ByteString var1 = (ByteString)this.token_;
            if (var1 instanceof String) {
               var1 = ByteString.copyFromUtf8((String)var1);
               this.token_ = var1;
               return var1;
            } else {
               return var1;
            }
         }

         @Override
         public String getUrl() {
            String var1 = (String)this.url_;
            if (!(var1 instanceof String)) {
               var1 = ((ByteString)var1).toStringUtf8();
               this.url_ = var1;
               return var1;
            } else {
               return var1;
            }
         }

         @Override
         public ByteString getUrlBytes() {
            ByteString var1 = (ByteString)this.url_;
            if (var1 instanceof String) {
               var1 = ByteString.copyFromUtf8((String)var1);
               this.url_ = var1;
               return var1;
            } else {
               return var1;
            }
         }

         @Override
         public boolean hasData() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public boolean hasToken() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public boolean hasUrl() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         protected FieldAccessorTable internalGetFieldAccessorTable() {
            return TopeProto2RequestBody.access$100()
               .ensureFieldAccessorsInitialized(TopeProto2RequestBody.RequestBody.class, TopeProto2RequestBody.RequestBody.Builder.class);
         }

         public final boolean isInitialized() {
            return !this.hasUrl() ? false : this.hasToken();
         }

         public TopeProto2RequestBody.RequestBody.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = (TopeProto2RequestBody.RequestBody)TopeProto2RequestBody.RequestBody.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (TopeProto2RequestBody.RequestBody)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder mergeFrom(Message var1) {
            if (var1 instanceof TopeProto2RequestBody.RequestBody) {
               return this.mergeFrom((TopeProto2RequestBody.RequestBody)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public TopeProto2RequestBody.RequestBody.Builder mergeFrom(TopeProto2RequestBody.RequestBody var1) {
            if (var1 == TopeProto2RequestBody.RequestBody.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasUrl()) {
                  this.bitField0_ |= 1;
                  this.url_ = var1.url_;
                  this.onChanged();
               }

               if (var1.hasToken()) {
                  this.bitField0_ |= 2;
                  this.token_ = var1.token_;
                  this.onChanged();
               }

               if (var1.hasData()) {
                  this.setData(var1.getData());
               }

               this.mergeUnknownFields(var1.getUnknownFields());
               return this;
            }
         }

         public TopeProto2RequestBody.RequestBody.Builder setData(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.data_ = var1;
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder setToken(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.token_ = var1;
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder setTokenBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.token_ = var1;
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder setUrl(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.url_ = var1;
            this.onChanged();
            return this;
         }

         public TopeProto2RequestBody.RequestBody.Builder setUrlBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.url_ = var1;
            this.onChanged();
            return this;
         }
      }
   }

   public interface RequestBodyOrBuilder extends MessageOrBuilder {
      ByteString getData();

      String getToken();

      ByteString getTokenBytes();

      String getUrl();

      ByteString getUrlBytes();

      boolean hasData();

      boolean hasToken();

      boolean hasUrl();
   }
}
