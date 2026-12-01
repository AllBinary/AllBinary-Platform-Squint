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
;; package org.allbinary.logic.visual.transform.template.util

(ns TransformTemplateCustomizerUtil (:require-macros [JR]))

(JR/register 'TransformTemplateCustomizerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformTemplateCustomizerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :CUSTOMIZER_NAME nil)
  (JR/fdefault this :BODY_VIEWNAMEKEY nil)
  (JR/fdefault this :TITLE_VIEWNAMEKEY nil)
  (JR/fdefault this :GLOBALS_NEW nil)
  (JR/fdefault this :GLOBALS_INSERT nil)
  (JR/fdefault this :GLOBALS_DELETE nil)
  (JR/fdefault this :GLOBALS_EDIT nil)
  (JR/fdefault this :GLOBALS_UPDATE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformTemplateCustomizerUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_commonStrings (volatile! nil) l_SPACE (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_SPACE (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/fset this :CUSTOMIZER_NAME (str (JR/s @l_SPACE) (JR/s (JR/sget 'CustomizerTransformInfoData "NAME"))))
        (JR/fset this :BODY_VIEWNAMEKEY (str (JR/s @l_SPACE) (JR/s (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :VIEWNAMEKEY))))
        (JR/fset this :TITLE_VIEWNAMEKEY (str (JR/s @l_SPACE) (JR/s (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :VIEWNAMEKEY))))
        (JR/fset this :GLOBALS_NEW (str (JR/s (JR/sget 'GLOBALS2 "NEW")) (JR/s @l_SPACE)))
        (JR/fset this :GLOBALS_INSERT (str (JR/s (JR/fget @l_commonStrings :INSERT)) (JR/s @l_SPACE)))
        (JR/fset this :GLOBALS_DELETE (str (JR/s (JR/fget @l_commonStrings :DELETE)) (JR/s @l_SPACE)))
        (JR/fset this :GLOBALS_EDIT (str (JR/s (JR/sget 'GLOBALS2 "EDIT")) (JR/s @l_SPACE)))
        (JR/fset this :GLOBALS_UPDATE (str (JR/s (JR/fget @l_commonStrings :UPDATE)) (JR/s @l_SPACE))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformTemplateCustomizerUtil)] (jinit_0 o) o))

    
(defn jm_getPageNameHack_2 [this p_viewName p_storeName]
  (let [ l_viewName (volatile! p_viewName) l_storeName (volatile! p_storeName) l_SPACE (volatile! nil) l_ONE_EMPTY_STRING_ARRAY (volatile! nil) l_hashMap (volatile! nil) l_replace (volatile! nil) l_rootViewName (volatile! nil)]
        (vreset! l_SPACE (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (vreset! l_ONE_EMPTY_STRING_ARRAY (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :ONE_EMPTY_STRING_ARRAY))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(str (JR/s @l_viewName) (JR/s @l_SPACE))]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(str (JR/s @l_storeName) (JR/s @l_SPACE))]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :CUSTOMIZER_NAME)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :BODY_VIEWNAMEKEY)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :TITLE_VIEWNAMEKEY)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :GLOBALS_NEW)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :GLOBALS_INSERT)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :GLOBALS_DELETE)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :GLOBALS_EDIT)]) @l_ONE_EMPTY_STRING_ARRAY)
        (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget this :GLOBALS_UPDATE)]) @l_ONE_EMPTY_STRING_ARRAY)
        (vreset! l_replace nil)
        (vreset! l_rootViewName (JR/invoke @l_replace :jm_all_1 @l_viewName))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "RootViewName for ObjectConfig: ") (JR/s @l_rootViewName)) this "getPageNameHack")))
        @l_rootViewName))
(JR/signature 'TransformTemplateCustomizerUtil :jm_getPageNameHack_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getPageNameHack_2)



