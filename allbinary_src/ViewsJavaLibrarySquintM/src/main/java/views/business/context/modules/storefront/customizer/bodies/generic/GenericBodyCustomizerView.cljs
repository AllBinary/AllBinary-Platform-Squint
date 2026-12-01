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
;; package views.business.context.modules.storefront.customizer.bodies.generic

(ns GenericBodyCustomizerView (:require-macros [JR]))

(JR/register 'GenericBodyCustomizerView 'HttpStoreComponentView '[DomNodeInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "None")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :body nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'GenericBodyCustomizerView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 (JR/fget this :body))
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_pageName (volatile! nil)]
        (vreset! l_pageName (JR/invoke (JR/scall 'TransformTemplateCustomizerUtil :jm_getInstance_0) :jm_getPageNameHack_2 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0) (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_pageName)
            (do
            (vreset! l_pageName (GenericBodyCustomizerView/jstatic_NAME))))
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'PageData :jm_getInstance_0) :NAME) @l_pageName)))
(JR/signature 'GenericBodyCustomizerView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_view_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (vreset! l_success (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke this :jm_getDoc_0)))
            (vreset! l_result (JR/invoke (StoreTransformer/jnew_2 (JR/fget this :abeClientInformation) (JR/invoke this :jm_getTransformInfoInterface_0)) :jm_translate_1 @l_success))
            (JR/jreturn (JR/scall 'StringEscapeUtils :jm_unescapeHtml3_1 @l_result)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



