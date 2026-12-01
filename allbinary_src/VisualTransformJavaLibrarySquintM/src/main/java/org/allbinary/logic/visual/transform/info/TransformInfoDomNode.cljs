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

(ns TransformInfoDomNode (:require-macros [JR]))

(JR/register 'TransformInfoDomNode nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :transformInfoInterface nil)
  (JR/fdefault this :mappedName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_transformInfoData (volatile! nil) l_attributes (volatile! nil) l_attrNode (volatile! nil) l_name (volatile! nil) l_nodeList (volatile! nil) l_stringBuffer (volatile! nil) l_objectFileNameNode (volatile! nil) l_objectFileName (volatile! nil) l_objectConfigFileNameNode (volatile! nil) l_objectConfigFileName (volatile! nil) l_templateFileNameNode (volatile! nil) l_templateFileName (volatile! nil) l_dataFileNameNode (volatile! nil) l_dataFileName (volatile! nil) l_templateAttrNode (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Constructing TransformInfo From TransformInfoDomNode: ") (JR/s (JR/invoke @l_node :jm_getNodeName_0))) this "TransformInfoDomNode(Node node)")))
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_attributes (JR/invoke @l_node :jm_getAttributes_0))
        (vreset! l_attrNode (JR/invoke @l_attributes :jm_getNamedItem_1 (JR/fget @l_transformInfoData :NAME)))
        (vreset! l_name (JR/invoke @l_attrNode :jm_getValue_0))
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (if (> (JR/invoke @l_nodeList :jm_getLength_0) 1)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Constructing Complete TransformInfo Node For: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_name)
                (JR/invoke @l_stringBuffer :jm_append_1 " with ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/invoke @l_nodeList :jm_getLength_0)))
                (JR/invoke @l_stringBuffer :jm_append_1 " children")
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "TransformInfoObjectConfigComponent(Node node)")))
            (vreset! l_objectFileNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :OBJECTFILENAME) @l_nodeList))
            (vreset! l_objectFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_objectFileNameNode))
            (vreset! l_objectConfigFileNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME) @l_nodeList))
            (vreset! l_objectConfigFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_objectConfigFileNameNode))
            (vreset! l_templateFileNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :TEMPLATEFILENAME) @l_nodeList))
            (vreset! l_templateFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_templateFileNameNode))
            (vreset! l_dataFileNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :DATAFILENAME) @l_nodeList))
            (vreset! l_dataFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_dataFileNameNode))
            (JR/fset this :transformInfoInterface (TransformInfo/jnew_5 @l_name @l_objectFileName @l_objectConfigFileName @l_templateFileName @l_dataFileName)))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Constructing Partial TransformInfo Node For: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_name)
                (JR/invoke @l_stringBuffer :jm_append_1 " with ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/invoke @l_nodeList :jm_getLength_0)))
                (JR/invoke @l_stringBuffer :jm_append_1 " children")
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "TransformInfoObjectConfigComponent(Node node)")))
            (JR/fset this :transformInfoInterface (TransformInfo/jnew_1 @l_name))))
        (vreset! l_templateAttrNode (JR/invoke @l_attributes :jm_getNamedItem_1 (JR/fget @l_transformInfoData :MAPPED)))
        (if (some? @l_templateAttrNode)
            (do
            (JR/fset this :mappedName (JR/invoke @l_templateAttrNode :jm_getValue_0)))
            (do
            (JR/fset this :mappedName (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0)))))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'TransformInfoDomNode)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :mappedName (JR/invoke @l_transformInfoInterface :jm_getName_0)))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_ [this p_transformInfoInterface p_mappedName]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_mappedName (volatile! p_mappedName)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :mappedName @l_mappedName))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_ jinit_2_oLjava_lang_String_Ljava_lang_String_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/lang/String;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_lang_String_]["Ljava/lang/String;Ljava/lang/String;" jinit_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_mappedName ]
  (let [o (JR/alloc 'TransformInfoDomNode)] (jinit_2 o p_transformInfoInterface p_mappedName) o))

    
(defn jinit_2_oLjava_lang_String_Ljava_lang_String_ [this p_name p_mappedName]
  (let [ l_name (volatile! p_name) l_mappedName (volatile! p_mappedName)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface (TransformInfo/jnew_1 @l_name))
        (JR/fset this :mappedName @l_mappedName))
  this)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :transformInfoInterface)))

    
(defn jm_getMappedName_0 [this]
  (let []
        (JR/fget this :mappedName)))

    
(defn jm_getReplaceKey_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_key (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "<transform:component name=\"")
        (JR/invoke @l_stringBuffer :jm_append_1 "body")
        (JR/invoke @l_stringBuffer :jm_append_1 "\"/>")
        (vreset! l_key (JR/to-string-of @l_stringBuffer))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Component Key: ") (JR/s @l_key)) this "getReplaceKey()")))
        @l_key))



