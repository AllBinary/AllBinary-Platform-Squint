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
;; package org.allbinary.logic.visual.transform.info.objectConfig

(ns GenericStoreTransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'GenericStoreTransformInfoObjectConfig 'TransformInfoObjectConfig '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (TransformInfoObjectConfig/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation))
  this)

(defn jnew_2 [p_abeClientInformation p_transformInfoInterface ]
  (let [o (JR/alloc 'GenericStoreTransformInfoObjectConfig)] (jinit_2 o p_abeClientInformation p_transformInfoInterface) o))

    
(defn jinit_3 [this p_abeClientInformation p_transformInfoInterface p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (TransformInfoObjectConfig/jinit_2 this @l_transformInfoInterface @l_document) (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_3 [p_abeClientInformation p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'GenericStoreTransformInfoObjectConfig)] (jinit_3 o p_abeClientInformation p_transformInfoInterface p_document) o))

    
(defn jinit_4 [this p_abeClientInformation p_transformInfoInterface p_name p_type]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type)]
        (TransformInfoObjectConfig/jinit_3 this @l_transformInfoInterface @l_name @l_type) (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_4 [p_abeClientInformation p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'GenericStoreTransformInfoObjectConfig)] (jinit_4 o p_abeClientInformation p_transformInfoInterface p_name p_type) o))

    
(defn jm_generate_1 [this p_objectConfigDocument]
  (let [ l_objectConfigDocument (volatile! p_objectConfigDocument) l_stringBuffer (volatile! nil) l_transformInfoHttpStoreInterface (volatile! nil) l_objectConfigDocumentString (volatile! nil) l_replaceHashMap (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfo: ")
            (if (some? (JR/invoke this :jm_getTransformInfoInterface_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "No Owner!?#@")))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "generate()")))
        (vreset! l_transformInfoHttpStoreInterface (JR/invoke this :jm_getTransformInfoInterface_0))
        (vreset! l_objectConfigDocumentString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_objectConfigDocument))
        (vreset! l_replaceHashMap (JR/invoke this :jm_createReplaceHashMap_2 @l_transformInfoHttpStoreInterface @l_objectConfigDocumentString))
        (JR/invoke this :jm_generate_2 @l_objectConfigDocumentString @l_replaceHashMap)))
(JR/signature 'GenericStoreTransformInfoObjectConfig :jm_generate_1 "Lorg/w3c/dom/Document;" 'jm_generate_1)

    
(defn jm_createReplaceHashMap_2 [this p_transformInfoHttpStoreInterface p_objectConfigDocumentString]
  (let [ l_transformInfoHttpStoreInterface (volatile! p_transformInfoHttpStoreInterface) l_objectConfigDocumentString (volatile! p_objectConfigDocumentString) l_storeName (volatile! nil) l_hashMap (volatile! nil) l_transformInfoObjectConfigData (volatile! nil) l_pageName (volatile! nil)]
        (vreset! l_storeName (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0))
        (vreset! l_hashMap (JR/invoke this :jm_createHashMap_2 @l_transformInfoHttpStoreInterface @l_objectConfigDocumentString))
        (vreset! l_transformInfoObjectConfigData (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0))
        (JR/invoke @l_hashMap :jm_put_2 (str (JR/s (JR/fget @l_transformInfoObjectConfigData :VARKEY)) (JR/s (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))) @l_storeName)
        (vreset! l_pageName (JR/invoke (JR/scall 'TransformTemplateCustomizerUtil :jm_getInstance_0) :jm_getPageNameHack_2 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0) @l_storeName))
        (JR/invoke @l_hashMap :jm_put_2 (str (JR/s (JR/fget @l_transformInfoObjectConfigData :VARKEY)) (JR/s (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARTIAL))) @l_pageName)
        @l_hashMap))
(JR/signature 'GenericStoreTransformInfoObjectConfig :jm_createReplaceHashMap_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoHttp;Ljava/lang/String;" 'jm_createReplaceHashMap_2)

    
(defn jm_createHashMap_2 [this p_transformInfoHttpStoreInterface p_objectConfigDocumentString]
  (let [ l_transformInfoHttpStoreInterface (volatile! p_transformInfoHttpStoreInterface) l_objectConfigDocumentString (volatile! p_objectConfigDocumentString) l_hashMap (volatile! nil) l_storeName (volatile! nil) l_propertiesHashMap (volatile! nil) l_templateNameOverride (volatile! nil) l_templateNameStringBuffer (volatile! nil) l_templateNameKey (volatile! nil) l_templateInterface (volatile! nil) l_selectedTemplate (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_storeName (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0))
        (vreset! l_propertiesHashMap (JR/invoke @l_transformInfoHttpStoreInterface :jm_getPropertiesHashMap_0))
        (vreset! l_templateNameOverride (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARTIAL))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TemplateNameOverride: ") (JR/s @l_templateNameOverride)) this "generate()")))
        (vreset! l_templateNameStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_templateNameStringBuffer :jm_append_1 @l_storeName)
        (JR/invoke @l_templateNameStringBuffer :jm_append_1 @l_templateNameOverride)
        (JR/invoke @l_templateNameStringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/invoke @l_templateNameStringBuffer :jm_append_1 (JR/sget 'RootTransformInfoData "NAME"))
        (vreset! l_templateNameKey (str (JR/s (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :VARKEY)) (JR/s (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OWNER))))
        (if (not (== (JR/invoke @l_objectConfigDocumentString :jm_indexOf_1 @l_templateNameKey) (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (vreset! l_templateInterface (JR/invoke (JR/scall 'TransformTemplateFactory :jm_getInstance_0) :jm_getInstance_4 (JR/fget this :abeClientInformation) (JR/to-string-of @l_templateNameStringBuffer) (JR/invoke @l_transformInfoHttpStoreInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_transformInfoHttpStoreInterface :jm_getPageContext_0)))
            (vreset! l_selectedTemplate (JR/invoke @l_templateInterface :jm_getName_0))
            (JR/invoke @l_hashMap :jm_put_2 @l_templateNameKey @l_selectedTemplate)))
        @l_hashMap))
(JR/signature 'GenericStoreTransformInfoObjectConfig :jm_createHashMap_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoHttp;Ljava/lang/String;" 'jm_createHashMap_2)

    
(defn jm_generate_2 [this p_objectConfigDocumentString p_hashMap]
  (let [ l_objectConfigDocumentString (volatile! p_objectConfigDocumentString) l_hashMap (volatile! p_hashMap) l_replace (volatile! nil) l_newObjectConfigDocument (volatile! nil)]
        (vreset! l_replace (Replace/jnew_1 @l_hashMap))
        (vreset! l_newObjectConfigDocument (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_replace :jm_all_1 @l_objectConfigDocumentString)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Final ObjectConfig: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_newObjectConfigDocument))) this "generate()")))
        @l_newObjectConfigDocument))
(JR/signature 'GenericStoreTransformInfoObjectConfig :jm_generate_2 "Ljava/lang/String;Ljava/util/HashMap;" 'jm_generate_2)



