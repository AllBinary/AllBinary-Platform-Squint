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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoDomNodeView (:require-macros [JR]))

(JR/register 'TransformInfoDomNodeView 'TransformInfoDomNode '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_ [this p_transformInfoInterface p_mapping]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_mapping (volatile! p_mapping)]
        (TransformInfoDomNode/jinit_2 this @l_transformInfoInterface @l_mapping) (jinitfields this))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_ jinit_2_oLjava_lang_String_Ljava_lang_String_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/lang/String;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_]["Ljava/lang/String;Ljava/lang/String;" jinit_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_mapping ]
  (let [o (JR/alloc 'TransformInfoDomNodeView)] (jinit_2 o p_transformInfoInterface p_mapping) o))

    
(defn jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (TransformInfoDomNode/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(declare jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ jinit_1_oLjava_lang_String_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_]["Ljava/lang/String;" jinit_1_oLjava_lang_String_]] (rest jargs) jargs))

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'TransformInfoDomNodeView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2_oLjava_lang_String_Ljava_lang_String_ [this p_name p_mappedName]
  (let [ l_name (volatile! p_name) l_mappedName (volatile! p_mappedName)]
        (TransformInfoDomNode/jinit_2 this @l_name @l_mappedName) (jinitfields this))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_name]
  (let [ l_name (volatile! p_name)]
        (TransformInfoDomNode/jinit_2 this @l_name nil) (jinitfields this))
  this)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_transformInfoData (volatile! nil) l_subViewNode (volatile! nil) l_viewNameAttr (volatile! nil) l_componentNodeAttributes (volatile! nil) l_mappedNameAttr (volatile! nil)]
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_subViewNode (JR/invoke @l_document :jm_createElement_1 (JR/fget @l_transformInfoData :NAME)))
        (vreset! l_viewNameAttr (JR/invoke @l_document :jm_createAttribute_1 (JR/fget @l_transformInfoData :NAME)))
        (JR/invoke @l_viewNameAttr :jm_setValue_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))
        (vreset! l_componentNodeAttributes (JR/invoke @l_subViewNode :jm_getAttributes_0))
        (JR/invoke @l_componentNodeAttributes :jm_setNamedItem_1 @l_viewNameAttr)
        (if (some? (JR/invoke this :jm_getMappedName_0))
            (do
            (vreset! l_mappedNameAttr (JR/invoke @l_document :jm_createAttribute_1 (JR/fget @l_transformInfoData :MAPPED)))
            (JR/invoke @l_mappedNameAttr :jm_setValue_1 (JR/invoke this :jm_getMappedName_0))
            (JR/invoke @l_componentNodeAttributes :jm_setNamedItem_1 @l_mappedNameAttr)))
        @l_subViewNode))
(JR/signature 'TransformInfoDomNodeView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



