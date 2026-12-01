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
;; package views.compound.objectConfig

(ns CompoundContextTransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'CompoundContextTransformInfoObjectConfig 'GenericStoreTransformInfoObjectConfig '[])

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

    
(defn jinit_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (GenericStoreTransformInfoObjectConfig/jinit_2 this @l_abeClientInformation @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_2 [p_abeClientInformation p_transformInfoInterface ]
  (let [o (JR/alloc 'CompoundContextTransformInfoObjectConfig)] (jinit_2 o p_abeClientInformation p_transformInfoInterface) o))

    
(defn jinit_3 [this p_abeClientInformation p_transformInfoInterface p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (GenericStoreTransformInfoObjectConfig/jinit_3 this @l_abeClientInformation @l_transformInfoInterface @l_document) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_3 [p_abeClientInformation p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'CompoundContextTransformInfoObjectConfig)] (jinit_3 o p_abeClientInformation p_transformInfoInterface p_document) o))

    
(defn jinit_4 [this p_abeClientInformation p_transformInfoInterface p_name p_type]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type)]
        (GenericStoreTransformInfoObjectConfig/jinit_4 this @l_abeClientInformation @l_transformInfoInterface @l_name @l_type) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_4 [p_abeClientInformation p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'CompoundContextTransformInfoObjectConfig)] (jinit_4 o p_abeClientInformation p_transformInfoInterface p_name p_type) o))

    
(defn jm_get_0 [this]
  (let [ l_storeName (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_templateNameOverride (volatile! nil) l_stringBuffer (volatile! nil) l_rootComponentInterface (volatile! nil) l_viewVector (volatile! nil) l_rootView (volatile! nil) l_startXMLHeader (volatile! nil) l_endXMLHeader (volatile! nil) l_size (volatile! nil) l_objectConfigTransformInfoDomNode (volatile! nil) l_templateKey (volatile! nil) l_componentInterface (volatile! nil) l_replacementViewString (volatile! nil) l_templateValue (volatile! nil) l_replace (volatile! nil) l_index (volatile! nil)]
        (vreset! l_storeName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))
        (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
        (vreset! l_templateNameOverride (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARTIAL))))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_storeName)
        (JR/invoke @l_stringBuffer :jm_append_1 @l_templateNameOverride)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'RootTransformInfoData "NAME"))
        (vreset! l_rootComponentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/to-string-of @l_stringBuffer) (JR/invoke this :jm_getTransformInfoInterface_0)))
        (vreset! l_viewVector (JR/invoke this :jm_getTransformDomNodes_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Root View Called with: ") (JR/s (JR/invoke @l_viewVector :jm_size_0))) this "get(transformInfoInterface)")))
        (vreset! l_rootView (JR/invoke @l_rootComponentInterface :jm_view_0))
        (vreset! l_startXMLHeader "<xsl:text disable-output-escaping=\"yes\" ><![CDATA[")
        (vreset! l_endXMLHeader "]]></xsl:text>")
        (vreset! l_size (JR/invoke @l_viewVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_objectConfigTransformInfoDomNode (JR/invoke @l_viewVector :jm_get_1 @l_index))
            (vreset! l_templateKey (JR/invoke @l_objectConfigTransformInfoDomNode :jm_getReplaceKey_0))
            (vreset! l_componentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/invoke (JR/invoke @l_objectConfigTransformInfoDomNode :jm_getTransformInfoInterface_0) :jm_getName_0) (JR/invoke this :jm_getTransformInfoInterface_0)))
            (vreset! l_replacementViewString (JR/invoke @l_componentInterface :jm_view_0))
            (vreset! l_replacementViewString (JR/scall 'DocumentToNode :jm_convertDocumentToNodeString_1 @l_replacementViewString))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_startXMLHeader)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_replacementViewString)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_endXMLHeader)
            (vreset! l_templateValue (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Replacing: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_templateKey)
                (JR/invoke @l_stringBuffer :jm_append_1 " with ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_templateValue)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "get()")))
            (vreset! l_replace (Replace/jnew_2 @l_templateKey @l_templateValue))
            (vreset! l_rootView (JR/invoke @l_replace :jm_all_1 @l_rootView))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "End: Result of a compound view: ") (JR/s @l_rootView)) this "get()")))
        @l_rootView))

    
(defn jm_createInputStream_0 [this]
  (let [ l_completeTemplateViewBytes (volatile! nil) l_bais (volatile! nil)]
        (vreset! l_completeTemplateViewBytes (JR/invoke (JR/invoke this :jm_get_0) :jm_getBytes_0))
        (vreset! l_bais (JR/jvm-new java.io.ByteArrayInputStream @l_completeTemplateViewBytes))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Template: ") (JR/s (JR/to-string-of (JR/new-string @l_completeTemplateViewBytes)))) this "createInputStream()")))
        @l_bais))



