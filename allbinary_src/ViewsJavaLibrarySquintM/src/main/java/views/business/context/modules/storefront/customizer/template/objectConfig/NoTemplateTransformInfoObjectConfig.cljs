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
;; package views.business.context.modules.storefront.customizer.template.objectConfig

(ns NoTemplateTransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'NoTemplateTransformInfoObjectConfig 'TransformInfoObjectConfig '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (TransformInfoObjectConfig/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'NoTemplateTransformInfoObjectConfig)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2 [this p_transformInfoInterface p_document]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (TransformInfoObjectConfig/jinit_2 this @l_transformInfoInterface @l_document) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_2 [p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'NoTemplateTransformInfoObjectConfig)] (jinit_2 o p_transformInfoInterface p_document) o))

    
(defn jinit_3 [this p_transformInfoInterface p_name p_type]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type)]
        (TransformInfoObjectConfig/jinit_3 this @l_transformInfoInterface @l_name @l_type) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_3 [p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'NoTemplateTransformInfoObjectConfig)] (jinit_3 o p_transformInfoInterface p_name p_type) o))

    
(defn jm_generate_1 [this p_objectConfigDocument]
  (let [ l_objectConfigDocument (volatile! p_objectConfigDocument) l_docString (volatile! nil) l_storeName (volatile! nil) l_viewName (volatile! nil) l_hashMap (volatile! nil) l_VARKEY (volatile! nil) l_pageName (volatile! nil) l_replace (volatile! nil) l_newObjectConfigDocument (volatile! nil)]
        (vreset! l_docString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_objectConfigDocument))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Initial ObjectConfig: ") (JR/s @l_docString)) this "generate()")))
        (vreset! l_storeName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))
        (vreset! l_viewName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_VARKEY (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :VARKEY))
        (JR/invoke @l_hashMap :jm_put_2 (str (JR/s @l_VARKEY) (JR/s (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))) @l_storeName)
        (JR/invoke @l_hashMap :jm_put_2 (str (JR/s @l_VARKEY) (JR/s (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OWNER))) @l_viewName)
        (vreset! l_pageName (JR/invoke (JR/scall 'TransformTemplateCustomizerUtil :jm_getInstance_0) :jm_getPageNameHack_2 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0) (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)))
        (JR/invoke @l_hashMap :jm_put_2 (str (JR/s @l_VARKEY) (JR/s (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARTIAL))) @l_pageName)
        (vreset! l_replace (Replace/jnew_1 @l_hashMap))
        (vreset! l_newObjectConfigDocument (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_replace :jm_all_1 @l_docString)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Final ObjectConfig: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_newObjectConfigDocument))) this "generate()")))
        @l_newObjectConfigDocument))
(JR/signature 'NoTemplateTransformInfoObjectConfig :jm_generate_1 "Lorg/w3c/dom/Document;" 'jm_generate_1)



