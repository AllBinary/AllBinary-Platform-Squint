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
;; package views.admin.inventory

(ns InventoryUploadMediaUtil (:require-macros [JR]))

(JR/register 'InventoryUploadMediaUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :mediaUtil nil)
  (JR/fdefault this :LARGEWIDTH 0)
  (JR/fdefault this :LARGEHEIGHT 0)
  (JR/fdefault this :MEDIUMWIDTH 0)
  (JR/fdefault this :MEDIUMHEIGHT 0)
  (JR/fdefault this :SMALLWIDTH 0)
  (JR/fdefault this :SMALLHEIGHT 0)
  (JR/fdefault this :SMALL nil)
  (JR/fdefault this :MEDIUM nil)
  (JR/fdefault this :LARGE nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :itemInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :mediaUtil (JR/scall 'MediaUtil :jm_getInstance_0))
    (JR/fset this :LARGEWIDTH 1024)
    (JR/fset this :LARGEHEIGHT 1024)
    (JR/fset this :MEDIUMWIDTH 256)
    (JR/fset this :MEDIUMHEIGHT 256)
    (JR/fset this :SMALLWIDTH 128)
    (JR/fset this :SMALLHEIGHT 128)
    (JR/fset this :SMALL "Small")
    (JR/fset this :MEDIUM "Medium")
    (JR/fset this :LARGE "Large")
  this)

    
(defn jinit_2 [this p_storeFrontInterface p_itemInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_itemInterface (volatile! p_itemInterface)]
    nil (jinitfields this)
        (JR/fset this :storeFrontInterface @l_storeFrontInterface)
        (JR/fset this :itemInterface @l_itemInterface))
  this)

(defn jnew_2 [p_storeFrontInterface p_itemInterface ]
  (let [o (JR/alloc 'InventoryUploadMediaUtil)] (jinit_2 o p_storeFrontInterface p_itemInterface) o))

    
(defn jm_saveFiles_3 [this p_byteArray p_fileName p_mediaData]
  (let [ l_byteArray (volatile! p_byteArray) l_fileName (volatile! p_fileName) l_mediaData (volatile! p_mediaData) l_fileUtil (volatile! nil) l_stringBuffer (volatile! nil) l_fullPath (volatile! nil) l_imageDirectoryFile (volatile! nil) l_originalImageFile (volatile! nil) l_uploadMedia (volatile! nil) l_isMediaSupported (volatile! nil) l_defaultMediaData (volatile! nil) l_isMediaResizable (volatile! nil) l_isConvertable (volatile! nil) l_smallImageFile (volatile! nil) l_mediumImageFile (volatile! nil) l_largeImageFile (volatile! nil) l_commonStrings (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Start FileName: ") (JR/s @l_fileName)) this "saveFiles()")))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_fileName)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Image File Name Was Null"))))
        (vreset! l_fileUtil (JR/scall 'FileUtil :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHostNamePath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))
        (vreset! l_fullPath (JR/to-string-of @l_stringBuffer))
        (vreset! l_imageDirectoryFile (JR/scall 'AbFile :jm_createAbFile_1 @l_fullPath))
        (if (not (JR/invoke @l_imageDirectoryFile :jm_isDirectory_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to save file to non existant directory"))))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fullPath)
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_mediaData :jm_getName_0))
        (vreset! l_originalImageFile (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving Original Image: ") (JR/s @l_originalImageFile)) this "saveFiles()")))
        (JR/invoke @l_originalImageFile :jm_createNewFile_0)
        (JR/invoke @l_fileUtil :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream @l_byteArray) @l_originalImageFile)
        (vreset! l_uploadMedia (JR/scall 'UploadMediaSingleton :jm_getInstance_0))
        (vreset! l_isMediaSupported (or (JR/invoke @l_uploadMedia :jm_isWriterSupported_1 (JR/invoke @l_mediaData :jm_getName_0)) (JR/invoke @l_uploadMedia :jm_isReaderSupported_1 (JR/invoke @l_mediaData :jm_getName_0))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Is Image Type: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_mediaData :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " supported: ")
            (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_isMediaSupported)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "saveFiles()")))
        (vreset! l_defaultMediaData (JR/scall 'MediaData :jm_getDefault_0))
        (JR/invoke this :jm_setFileNames_1 @l_fileName)
        (if @l_isMediaSupported
            (do
            (vreset! l_isMediaResizable (JR/invoke @l_uploadMedia :jm_isWriterMedia_2 (JR/invoke @l_mediaData :jm_getName_0) (JR/fget (JR/scall 'MediaTypeData :jm_getInstance_0) :RESIZABLE_MEDIA)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Is ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_mediaData))
                (JR/invoke @l_stringBuffer :jm_append_1 " Image Resize Supported:")
                (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_uploadMedia :jm_isSupported_1 (JR/invoke @l_mediaData :jm_getName_0)))
                (JR/invoke @l_stringBuffer :jm_append_1 " WriterMedia: ")
                (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_isMediaResizable)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "saveFiles()")))
            (if @l_isMediaResizable
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving Small Image: ") (JR/s (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0))) this "saveFiles()")))
                (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0) @l_fullPath @l_mediaData (JR/fget this :SMALLWIDTH) (JR/fget this :SMALLHEIGHT))
                (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getMediumImage_0) @l_fullPath @l_mediaData (JR/fget this :MEDIUMWIDTH) (JR/fget this :MEDIUMHEIGHT))
                (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getLargeImage_0) @l_fullPath @l_mediaData (JR/fget this :LARGEWIDTH) (JR/fget this :LARGEHEIGHT)))
                (do
                (vreset! l_isConvertable (JR/invoke @l_mediaData :jm_isConvertableTo_1 @l_defaultMediaData))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Converting: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_defaultMediaData :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " into ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_mediaData :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " if Convertable is it: ")
                    (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_isConvertable)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "saveFiles()")))
                (if @l_isConvertable
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving Small Image: ") (JR/s (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0))) this "saveFiles()")))
                    (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0) @l_fullPath @l_defaultMediaData (JR/fget this :SMALLWIDTH) (JR/fget this :SMALLHEIGHT))
                    (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getMediumImage_0) @l_fullPath @l_defaultMediaData (JR/fget this :MEDIUMWIDTH) (JR/fget this :MEDIUMHEIGHT))
                    (JR/invoke (JR/fget this :mediaUtil) :jm_saveImageFile_6 @l_originalImageFile (JR/invoke (JR/fget this :itemInterface) :jm_getLargeImage_0) @l_fullPath @l_defaultMediaData (JR/fget this :LARGEWIDTH) (JR/fget this :LARGEHEIGHT)))
                    (do
                    (vreset! l_smallImageFile (JR/scall 'AbFile :jm_createAbFile_1 (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0)))
                    (JR/invoke @l_smallImageFile :jm_createNewFile_0)
                    (JR/invoke @l_fileUtil :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream @l_byteArray) @l_smallImageFile)
                    (vreset! l_mediumImageFile (JR/scall 'AbFile :jm_createAbFile_1 (JR/invoke (JR/fget this :itemInterface) :jm_getMediumImage_0)))
                    (JR/invoke @l_smallImageFile :jm_createNewFile_0)
                    (JR/invoke @l_fileUtil :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream @l_byteArray) @l_mediumImageFile)
                    (vreset! l_largeImageFile (JR/scall 'AbFile :jm_createAbFile_1 (JR/invoke (JR/fget this :itemInterface) :jm_getSmallImage_0)))
                    (JR/invoke @l_largeImageFile :jm_createNewFile_0)
                    (JR/invoke @l_fileUtil :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream @l_byteArray) @l_largeImageFile)))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :END) this "saveFiles()")))
        (JR/fget this :itemInterface)))
(JR/signature 'InventoryUploadMediaUtil :jm_saveFiles_3 "[BLjava/lang/String;Lorg/allbinary/logic/visual/media/MediaData;" 'jm_saveFiles_3)

    
(defn jm_setFileNames_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName) l_stringBuffer (volatile! nil) l_END (volatile! nil) l_newImageFileName (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'MediaData :jm_getDefault_0) :jm_getName_0))
        (vreset! l_END (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SMALL))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_END)
        (vreset! l_newImageFileName (JR/to-string-of @l_stringBuffer))
        (JR/invoke (JR/fget this :itemInterface) :jm_setSmallImage_1 @l_newImageFileName)
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :MEDIUM))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_END)
        (vreset! l_newImageFileName (JR/to-string-of @l_stringBuffer))
        (JR/invoke (JR/fget this :itemInterface) :jm_setMediumImage_1 @l_newImageFileName)
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :LARGE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_END)
        (vreset! l_newImageFileName (JR/to-string-of @l_stringBuffer))
        (JR/invoke (JR/fget this :itemInterface) :jm_setLargeImage_1 @l_newImageFileName)))
(JR/signature 'InventoryUploadMediaUtil :jm_setFileNames_1 "Ljava/lang/String;" 'jm_setFileNames_1)



