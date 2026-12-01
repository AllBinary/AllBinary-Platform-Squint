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
;; package org.allbinary.logic.visual.media

(ns MediaData (:require-macros [JR]))

(JR/register 'MediaData nil '[])

(def jsv_hashMap (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_hashMap)
(defn jstatic_set_hashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashMap v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :type nil)
  (JR/fdefault this :extension nil)
  this)

    
(defn jinit_1 [this p_a_Name]
  (let [ l_a_Name (volatile! p_a_Name)]
    nil (jinitfields this)
        (JR/fset this :name @l_a_Name)
        (JR/fset this :extension (str (JR/s ".") (JR/s (JR/fget this :name))))
        (JR/fset this :type (JR/fget (JR/scall 'MediaTypeData :jm_getInstance_0) :NOT_RESIZABLE_MEDIA))
        (JR/invoke (MediaData/jstatic_hashMap) :jm_put_2 @l_a_Name this))
  this)

(defn jnew_1 [p_a_Name ]
  (let [o (JR/alloc 'MediaData)] (jinit_1 o p_a_Name) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_getExtension_0 [this]
  (let []
        (JR/fget this :extension)))

    
(defn jm_isConvertableTo_1 [this p_mediaData]
  (let [ l_mediaData (volatile! p_mediaData)](JR/method
        (if (and (JR/eq this (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :GIF)) (JR/eq @l_mediaData (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG)))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'MediaData :jm_isConvertableTo_1 "Lorg/allbinary/logic/visual/media/MediaData;" 'jm_isConvertableTo_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_get_1 [p_a_Name]
  (let [this nil l_a_Name (volatile! p_a_Name) l_mediaData (volatile! nil)]
        (vreset! l_mediaData (JR/invoke (MediaData/jstatic_hashMap) :jm_get_1 @l_a_Name))
        (if (some? @l_mediaData)
            (do
            @l_mediaData)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such MediaData"))))))

    
(defn jm_getDefault_0 []
  (let [this nil]
        (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG)))

    
(defn jm_toHashMap_0 []
  (let [this nil]
        (MediaData/jstatic_hashMap)))



