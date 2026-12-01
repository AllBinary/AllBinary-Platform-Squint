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
;; package org.allbinary.logic.visual.transform.info.objectConfig.generator

(ns StoreFileGenerator (:require-macros [JR]))

(JR/register 'StoreFileGenerator 'TransformInfoObjectConfigGenerator '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :output nil)
  (JR/fdefault this :fileAbPath nil)
  (JR/fdefault this :file nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_httpTransformInfoInterface (volatile! nil) l_weblisketSession (volatile! nil) l_stringBuffer (volatile! nil) l_abPath (volatile! nil) l_fileName (volatile! nil) l_stringValidationUtil (volatile! nil) l_transformInfoHttpStoreInterface (volatile! nil) l_outputMappingHashMap (volatile! nil) l_replace (volatile! nil) l_tempOutput (volatile! nil)]
    (TransformInfoObjectConfigGenerator/jinit_0 this) (jinitfields this)
        (vreset! l_httpTransformInfoInterface @l_transformInfoInterface)
        (vreset! l_weblisketSession (WeblisketSession/jnew_2 (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0)))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_weblisketSession :jm_getStoreName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_fileName (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_get_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :FILE)))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_fileName)
            (do
            (vreset! l_transformInfoHttpStoreInterface @l_transformInfoInterface)
            (vreset! l_fileName (JR/invoke (JR/invoke @l_transformInfoInterface :jm_getName_0) :jm_substring_1 (int (JR/unchecked-add (JR/invoke (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0) :jm_length_0) 1))))
            (vreset! l_outputMappingHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_outputMappingHashMap :jm_put_2 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :PREVIEW) "Preview")
            (JR/invoke @l_outputMappingHashMap :jm_put_2 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :SMALL_PREVIEW) "SmallPreview")
            (JR/invoke @l_outputMappingHashMap :jm_put_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (vreset! l_replace (Replace/jnew_1 @l_outputMappingHashMap))
            (vreset! l_fileName (JR/invoke @l_replace :jm_all_1 @l_fileName))))
        (if (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_fileName)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "TransformInfoObjectConfigGenerator FileName Not Specified"))))
        (vreset! l_tempOutput (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_get_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :NAME)))
        (if (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_tempOutput)
            (do
            (vreset! l_tempOutput (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :DEFAULT))))
        (JR/fset this :output @l_tempOutput)
        (if (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/fget this :output))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "TransformInfoObjectConfigGenerator Output=extension Not Specified"))))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :output))
        (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_abPath) (JR/to-string-of @l_stringBuffer)))
        (JR/fset this :fileAbPath @l_abPath)
        (JR/fset this :file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/fget this :fileAbPath)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "File: ") (JR/s (JR/to-string-of (JR/fget this :fileAbPath)))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'StoreFileGenerator)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_process_1 [this p_input]
  (let [ l_input (volatile! p_input) l_inputStream (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing" this (JR/fget (JR/fget this :commonStrings) :PROCESS))))
        (if (not (JR/invoke (JR/fget this :file) :jm_exists_0))
            (do
            (JR/invoke (JR/fget this :file) :jm_createNewFile_0)))
        (if (JR/invoke (JR/fget this :file) :jm_exists_0)
            (do
            (vreset! l_inputStream (JR/jvm-new java.io.ByteArrayInputStream (JR/invoke @l_input :jm_getBytes_0)))
            (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_write_2 @l_inputStream (JR/fget this :file)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Could Not Create: ") (JR/s (JR/to-string-of (JR/fget this :fileAbPath))))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processed" this (JR/fget (JR/fget this :commonStrings) :PROCESS))))
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
(JR/signature 'StoreFileGenerator :jm_process_1 "Ljava/lang/String;" 'jm_process_1)



