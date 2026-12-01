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
;; package org.allbinary.image

(ns ImageCache (:require-macros [JR]))

(JR/register 'ImageCache 'ImageCacheBase '[])

(def jsv_NULL_IMAGE_CACHE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_IMAGE_CACHE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_IMAGE_CACHE)
(defn jstatic_set_NULL_IMAGE_CACHE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_IMAGE_CACHE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_IMAGE_CACHE (ImageCache/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :systemWrapper nil)
  (JR/fdefault this :tsUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :systemWrapper (JR/scall 'ABSystemWrapper :jm_getInstance_0))
    (JR/fset this :tsUtil (JR/scall 'TsUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (ImageCacheBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageCache)] (jinit_0 o) o))

    
(defn jm_get_3 [this p_caller p_width p_height]
  (let [ l_caller (volatile! p_caller) l_width (volatile! p_width) l_height (volatile! p_height) l_foundIndex (volatile! nil) l_image (volatile! nil)]
        (vreset! l_foundIndex (JR/invoke this :jm_getIndexWH_2 @l_width @l_height))
        (vreset! l_image (JR/invoke this :jm_getFromAvailable_3 @l_foundIndex @l_width @l_height))
        (if (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE"))
            (do
            (JR/fset this :volume (JR/add (JR/fget this :volume) (JR/imul @l_width @l_height)))
            (if (> (JR/fget this :volume) 32000)
                (do
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/fset this :volume 0)))
            (vreset! l_image (JR/invoke this :jm_createImage_3 @l_caller @l_width @l_height))
            (if (== @l_foundIndex (int (JR/unchecked-negate (JR/c2i 1))))
                (do
                (vreset! l_foundIndex (JR/fget this :nextIndex))
                (JR/aset* (JR/fget this :widths) (JR/fget this :nextIndex) @l_width)
                (JR/aset* (JR/fget this :heights) (JR/fget this :nextIndex) @l_height)
                (JR/finc this :nextIndex 1 :any false)))
            (JR/invoke (JR/aget* (JR/fget this :listOfList) @l_foundIndex) :jm_add_1 @l_image)))
        @l_image))
(JR/signature 'ImageCache :jm_get_3 "Ljava/lang/String;II" 'jm_get_3)

    
(defn jm_get_1 [this p_key]
  (let [ l_key (volatile! p_key) l_resourceUtil (volatile! nil) l_resourceId (volatile! nil) l_image (volatile! nil) l_inputStream (volatile! nil) l_e (volatile! nil)]
        (vreset! l_resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
        (vreset! l_resourceId (JR/invoke @l_resourceUtil :jm_getResourceId_1 @l_key))
        (vreset! l_image (JR/invoke this :jm_getImage_1 @l_resourceId))
        (if (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE"))
            (do
            (vreset! l_inputStream nil)
            (try (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/scall 'Memory :jm_getInfo_0) this (JR/fget (JR/fget this :commonStrings) :GET))
                (vreset! l_image (JR/invoke this :jm_createImage_2 @l_key @l_inputStream)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception: Trying Again After GC" this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "InputStream: ") :jm_append_1 (JR/to-string-of @l_inputStream))) this (JR/fget (JR/fget this :commonStrings) :GET))
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/scall 'Memory :jm_getInfo_0) this (JR/fget (JR/fget this :commonStrings) :GET))
                (java.lang.Thread/sleep 100)
                (vreset! l_image (JR/invoke this :jm_createImage_2 @l_key @l_inputStream))) :else (throw jt)))))
            (JR/invoke (JR/fget this :hashtable) :jm_put_2 @l_resourceId @l_image)))
        @l_image))
(JR/signature 'ImageCache :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)

    
(defn jm_getIndex_1 [this p_key]
  (let [ l_key (volatile! p_key) l_gdResources (volatile! nil) l_resourceStringArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_gdResources (JR/scall 'GDResources :jm_getInstance_0))
        (vreset! l_resourceStringArray (JR/fget @l_gdResources :resourceStringArray))
        (vreset! l_size (JR/alen @l_resourceStringArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (JR/eq (JR/aget* @l_resourceStringArray @l_index) @l_key)
                (do
                (JR/jreturn @l_index)))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "unable to find key: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_key))) this (JR/fget (JR/fget this :commonStrings) :RUN))
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
(JR/signature 'ImageCache :jm_getIndex_1 "Ljava/lang/Object;" 'jm_getIndex_1)

    
(defn jm_createImage_2 [this p_key p_inputStream]
  (let [ l_key (volatile! p_key) l_inputStream (volatile! p_inputStream)]
        (JR/scall 'Image :jm_createImageLater_3 @l_key (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1))))))
(JR/signature 'ImageCache :jm_createImage_2 "Ljava/lang/Object;Ljava/io/InputStream;" 'jm_createImage_2)

    
(defn jm_isLazy_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))



