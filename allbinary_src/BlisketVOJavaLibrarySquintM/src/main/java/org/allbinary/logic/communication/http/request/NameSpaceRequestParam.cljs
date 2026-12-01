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
;; package org.allbinary.logic.communication.http.request

(ns NameSpaceRequestParam (:require-macros [JR]))

(JR/register 'NameSpaceRequestParam nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :nameSpaceVector nil)
  (JR/fdefault this :nameSpacePropertiesHashMap nil)
  (JR/fdefault this :value nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_nameSpace p_value]
  (let [ l_nameSpace (volatile! p_nameSpace) l_value (volatile! p_value) l_beginIndex (volatile! nil) l_packages (volatile! nil) l_sepTokenizer (volatile! nil) l_nameSpaceWithPropertiesVector (volatile! nil) l_nameSpaceAndPropertiesTokenizer (volatile! nil) l_packageIndex (volatile! nil) l_list (volatile! nil) l_index (volatile! nil) l_size (volatile! nil) l_nameSpaceWithProperties (volatile! nil) l_nameSpaceAndPropertiesVector (volatile! nil) l_packageName (volatile! nil) l_properties (volatile! nil) l_packagePropertiesHashMap (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :nameSpaceVector (BasicArrayListD/jnew_0))
        (JR/fset this :nameSpacePropertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/fset this :value @l_value)
        (vreset! l_beginIndex (JR/invoke @l_nameSpace :jm_indexOf_1 (JR/sget 'NameSpaceRequestParamData "NAME")))
        (if (< @l_beginIndex 0)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not a NameSpaceRequest"))))
        (vreset! l_packages (JR/invoke @l_nameSpace :jm_substring_1 (int (JR/unchecked-add (int (JR/unchecked-add @l_beginIndex (JR/invoke (JR/sget 'NameSpaceRequestParamData "NAME") :jm_length_0))) (JR/invoke (JR/sget 'NameSpaceRequestParamData "SEP") :jm_length_0)))))
        (vreset! l_sepTokenizer (Tokenizer/jnew_1 (JR/sget 'NameSpaceRequestParamData "SEP")))
        (vreset! l_nameSpaceWithPropertiesVector (JR/invoke @l_sepTokenizer :jm_getTokensFromString_2 @l_packages (BasicArrayListD/jnew_0)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nSep Tokens: ") (JR/s (JR/to-string-of @l_nameSpaceWithPropertiesVector))) this "NameSpaceRequestParam()")))
        (vreset! l_nameSpaceAndPropertiesTokenizer (Tokenizer/jnew_1 (JR/sget 'NameSpaceRequestParamData "PROPERTIES")))
        (vreset! l_packageIndex 0)
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_index 0)
        (vreset! l_size (JR/invoke @l_nameSpaceWithPropertiesVector :jm_size_0))
        (JR/jwhile false false (< @l_index @l_size)
            (vreset! l_nameSpaceWithProperties (JR/invoke @l_nameSpaceWithPropertiesVector :jm_get_1 (JR/vinc l_index 1 :int true)))
            (JR/invoke @l_list :jm_clear_0)
            (vreset! l_nameSpaceAndPropertiesVector (JR/invoke @l_nameSpaceAndPropertiesTokenizer :jm_getTokensFromString_2 @l_nameSpaceWithProperties @l_list))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nPackageName and PackageName Properties Tokens: ") (JR/s (JR/to-string-of @l_nameSpaceAndPropertiesVector))) this "NameSpaceRequestParam()")))
            (if (> (JR/invoke @l_nameSpaceAndPropertiesVector :jm_size_0) 0)
                (do
                (vreset! l_packageName (JR/invoke @l_nameSpaceAndPropertiesVector :jm_get_1 0))
                (if (nil? @l_packageName)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Package Name Is Null"))))
                (JR/invoke (JR/fget this :nameSpaceVector) :jm_add_1 @l_packageName)
                (if (> (JR/invoke @l_nameSpaceAndPropertiesVector :jm_size_0) 1)
                    (do
                    (vreset! l_properties (JR/invoke @l_nameSpaceAndPropertiesVector :jm_get_1 1))
                    (vreset! l_packagePropertiesHashMap (JR/invoke this :jm_generatePackagePropertiesHashMap_1 @l_properties))
                    (JR/invoke (JR/fget this :nameSpacePropertiesHashMap) :jm_put_2 (JR/s @l_packageIndex) @l_packagePropertiesHashMap)))
                (JR/vinc l_packageIndex 1 :int false))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "NameSpace: ") (JR/s (JR/to-string-of (JR/fget this :nameSpaceVector)))) this "NameSpaceRequestParam()"))))
  this)

(defn jnew_2 [p_nameSpace p_value ]
  (let [o (JR/alloc 'NameSpaceRequestParam)] (jinit_2 o p_nameSpace p_value) o))

    
(defn jm_getPackages_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "NameSpace: ") (JR/s (JR/to-string-of (JR/fget this :nameSpaceVector)))) this "getPackages()")))
        (JR/fget this :nameSpaceVector)))

    
(defn jm_getPackageProperties_1 [this p_packageIndex]
  (let [ l_packageIndex (volatile! p_packageIndex) l_packagePropertiesHashMap (volatile! nil)]
        (vreset! l_packagePropertiesHashMap (JR/invoke (JR/fget this :nameSpacePropertiesHashMap) :jm_get_1 (JR/s @l_packageIndex)))
        (if (nil? @l_packagePropertiesHashMap)
            (do
            (vreset! l_packagePropertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Package Properties: ") (JR/s (JR/to-string-of @l_packagePropertiesHashMap))) this "getPackagesProperties()")))
        @l_packagePropertiesHashMap))
(JR/signature 'NameSpaceRequestParam :jm_getPackageProperties_1 "I" 'jm_getPackageProperties_1)

    
(defn jm_getValue_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nValue: ") (JR/s (JR/fget this :value))) this "getValue()")))
        (JR/fget this :value)))

    
(defn jm_generatePackagePropertiesHashMap_1 [this p_properties]
  (let [ l_properties (volatile! p_properties) l_propertiesTokenizer (volatile! nil) l_packagePropertiesHashMap (volatile! nil) l_propertyVector (volatile! nil) l_list (volatile! nil) l_propertyTokenizer (volatile! nil) l_index (volatile! nil) l_size (volatile! nil) l_property (volatile! nil) l_propertyNameValueVector (volatile! nil) l_index2 (volatile! nil) l_propertyName (volatile! nil) l_propertyValue (volatile! nil)]
        (vreset! l_propertiesTokenizer (Tokenizer/jnew_1 (JR/sget 'NameSpaceRequestParamData "PROPERTIESSEPARATOR")))
        (vreset! l_packagePropertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_propertyVector (JR/invoke @l_propertiesTokenizer :jm_getTokensFromString_2 @l_properties (BasicArrayListD/jnew_0)))
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_propertyTokenizer (Tokenizer/jnew_1 (JR/fget (JR/scall 'HtmlNameMathData :jm_getInstance_0) :EQUALS)))
        (vreset! l_index 0)
        (vreset! l_size (JR/invoke @l_propertyVector :jm_size_0))
        (JR/jwhile false false (< @l_index @l_size)
            (vreset! l_property (JR/invoke @l_propertyVector :jm_get_1 @l_index))
            (JR/invoke @l_list :jm_clear_0)
            (vreset! l_propertyNameValueVector (JR/invoke @l_propertyTokenizer :jm_getTokensFromString_2 @l_property @l_list))
            (vreset! l_index2 0)
            (JR/jwhile false false (< @l_index2 (JR/invoke @l_propertyNameValueVector :jm_size_0))
                (vreset! l_propertyName (JR/invoke @l_propertyNameValueVector :jm_get_1 (JR/vinc l_index2 1 :int true)))
                (if (> (JR/invoke @l_propertyNameValueVector :jm_size_0) 1)
                    (do
                    (vreset! l_propertyValue (JR/invoke @l_propertyNameValueVector :jm_get_1 (JR/vinc l_index2 1 :int true)))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "\nProperty Name: ") (JR/s @l_propertyName))) (JR/s "\nProperty Value: "))) (JR/s @l_propertyValue)) this "generatePackagePropertiesHashMap()")))
                    (JR/invoke @l_packagePropertiesHashMap :jm_put_2 @l_propertyName @l_propertyValue))
                    (do
                    (JR/invoke @l_packagePropertiesHashMap :jm_put_2 @l_propertyName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))))
        @l_packagePropertiesHashMap))
(JR/signature 'NameSpaceRequestParam :jm_generatePackagePropertiesHashMap_1 "Ljava/lang/String;" 'jm_generatePackagePropertiesHashMap_1)



