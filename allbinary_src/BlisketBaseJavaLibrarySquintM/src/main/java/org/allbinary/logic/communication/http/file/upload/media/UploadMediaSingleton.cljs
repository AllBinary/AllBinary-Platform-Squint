;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.http.file.upload.media

(ns UploadMediaSingleton (:require-macros [JR]))

(JR/register 'UploadMediaSingleton nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_uploadMedia (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_uploadMedia [] (JR/ensure-init jclinit-state jclinit) @jsv_uploadMedia)
(defn jstatic_set_uploadMedia [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_uploadMedia v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :readerFileTypesHashMap nil)
  (JR/fdefault this :writerFileTypesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_hashMap (volatile! nil) l_set (volatile! nil) l_mediaDataNameArray (volatile! nil) l_size (volatile! nil) l_mediaDataName (volatile! nil) l_mediaData (volatile! nil) l_index (volatile! nil) l_mediaIOUtil (volatile! nil) l_RESIZABLE_MEDIA (volatile! nil) l_readerFileTypes (volatile! nil) l_writerFileTypes (volatile! nil) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :readerFileTypesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/fset this :writerFileTypesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_hashMap (JR/scall 'MediaData :jm_toHashMap_0))
        (vreset! l_set (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_mediaDataNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_mediaDataNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_mediaDataName (JR/aget* @l_mediaDataNameArray @l_index))
            (vreset! l_mediaData (JR/invoke @l_hashMap :jm_get_1 @l_mediaDataName))
            (JR/invoke (JR/fget this :readerFileTypesHashMap) :jm_put_2 (JR/invoke @l_mediaData :jm_getName_0) (JR/invoke @l_mediaData :jm_getType_0))))
        (vreset! l_mediaIOUtil (JR/scall 'MediaIOUtil :jm_getInstance_0))
        (vreset! l_RESIZABLE_MEDIA (JR/fget (JR/scall 'MediaTypeData :jm_getInstance_0) :RESIZABLE_MEDIA))
        (vreset! l_readerFileTypes (JR/invoke @l_mediaIOUtil :jm_getReaderFormatNames_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_readerFileTypes)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :readerFileTypesHashMap) :jm_put_2 (JR/aget* @l_readerFileTypes @l_index) @l_RESIZABLE_MEDIA)))
        (vreset! l_writerFileTypes (JR/invoke @l_mediaIOUtil :jm_getWriterFormatNames_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_writerFileTypes)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :writerFileTypesHashMap) :jm_put_2 (JR/aget* @l_writerFileTypes @l_index) @l_RESIZABLE_MEDIA)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Supported Media Readers: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :readerFileTypesHashMap)))
            (JR/invoke @l_stringBuffer :jm_append_1 " Writers: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :writerFileTypesHashMap)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UploadMediaSingleton)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil](JR/method
        (JR/locking (UploadMediaSingleton/jstatic_CLASS_LOCK_OBJECT)
            (if (nil? (UploadMediaSingleton/jstatic_uploadMedia))
                (do
                (UploadMediaSingleton/jstatic_set_uploadMedia (UploadMediaSingleton/jnew_0))))
            (JR/jreturn (UploadMediaSingleton/jstatic_uploadMedia))))))

    
(defn jm_isReaderSupported_1 [this p_mediaFileType]
  (let [ l_mediaFileType p_mediaFileType]
        (JR/invoke (JR/fget this :readerFileTypesHashMap) :jm_containsKey_1 l_mediaFileType)))
(JR/signature 'UploadMediaSingleton :jm_isReaderSupported_1 "Ljava/lang/String;" 'jm_isReaderSupported_1)

    
(defn jm_isWriterSupported_1 [this p_mediaFileType]
  (let [ l_mediaFileType p_mediaFileType]
        (JR/invoke (JR/fget this :readerFileTypesHashMap) :jm_containsKey_1 l_mediaFileType)))
(JR/signature 'UploadMediaSingleton :jm_isWriterSupported_1 "Ljava/lang/String;" 'jm_isWriterSupported_1)

    
(defn jm_isSupported_1 [this p_mediaFileType]
  (let [ l_mediaFileType p_mediaFileType]
        (and (JR/invoke this :jm_isReaderSupported_1 l_mediaFileType) (JR/invoke this :jm_isWriterSupported_1 l_mediaFileType))))
(JR/signature 'UploadMediaSingleton :jm_isSupported_1 "Ljava/lang/String;" 'jm_isSupported_1)

    
(defn jm_isMedia_2 [this p_mediaFileType p_aMediaType]
  (let [ l_mediaFileType p_mediaFileType l_aMediaType p_aMediaType]
        (and (JR/invoke this :jm_isReaderMedia_2 l_mediaFileType l_aMediaType) (JR/invoke this :jm_isWriterMedia_2 l_mediaFileType l_aMediaType))))
(JR/signature 'UploadMediaSingleton :jm_isMedia_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_isMedia_2)

    
(defn jm_isReaderMedia_2 [this p_mediaFileType p_aMediaType]
  (let [ l_mediaFileType p_mediaFileType l_aMediaType p_aMediaType]
        (UploadMediaSingleton/jm_isMedia_3 this l_mediaFileType l_aMediaType (JR/fget this :readerFileTypesHashMap))))
(JR/signature 'UploadMediaSingleton :jm_isReaderMedia_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_isReaderMedia_2)

    
(defn jm_isWriterMedia_2 [this p_mediaFileType p_aMediaType]
  (let [ l_mediaFileType p_mediaFileType l_aMediaType p_aMediaType]
        (UploadMediaSingleton/jm_isMedia_3 this l_mediaFileType l_aMediaType (JR/fget this :writerFileTypesHashMap))))
(JR/signature 'UploadMediaSingleton :jm_isWriterMedia_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_isWriterMedia_2)

    
(defn jm_isMedia_3 [this p_mediaFileType p_aMediaType p_hashMap]
  (let [ l_mediaFileType p_mediaFileType l_aMediaType p_aMediaType l_hashMap p_hashMap l_mediaType (volatile! nil)]
        (if (JR/invoke l_hashMap :jm_containsKey_1 l_mediaFileType)
            (do
            (vreset! l_mediaType (JR/invoke l_hashMap :jm_get_1 l_mediaFileType))
            (if (== (JR/invoke @l_mediaType :jm_compareTo_1 l_aMediaType) 0)
                (do
                true)
                (do
                false)))
            (do
            false))))
(JR/signature 'UploadMediaSingleton :jm_isMedia_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_isMedia_3)



